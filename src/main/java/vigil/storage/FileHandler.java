package vigil.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * The only class that touches files. One record per line, fields separated by |,
 * and the first field is always the record's id.
 *
 * Every read and write holds a lock that other Vigil windows also respect,
 * and upsert() changes one record without disturbing the others.
 */
public final class FileHandler {

    private FileHandler() { }

    /** What to do while the lock is held. */
    private interface LockedWork<T> {
        T run() throws IOException;
    }

    /** All records of the file, or an empty list if the file does not exist yet. */
    public static List<String> readLines(Path file) throws IOException {
        return withLock(file, () -> readUnlocked(file));
    }

    /** Saves ONE record: replaces the line with the same id, or adds it. */
    public static void upsert(Path file, String line) throws IOException {
        withLock(file, () -> {
            List<String> lines = readUnlocked(file);          // read again: another window may have saved
            String id = idOf(line);
            boolean replaced = false;
            for (int i = 0; i < lines.size(); i++) {
                if (idOf(lines.get(i)).equals(id)) {
                    lines.set(i, line);
                    replaced = true;
                }
            }
            if (!replaced) {
                lines.add(line);
            }
            writeUnlocked(file, lines);
            return null;
        });
    }

    /** Deletes ONE record by id. */
    public static void remove(Path file, String id) throws IOException {
        withLock(file, () -> {
            List<String> lines = readUnlocked(file);
            lines.removeIf(l -> idOf(l).equals(id));
            writeUnlocked(file, lines);
            return null;
        });
    }

    /**
     * Replaces the whole file. Only for files with a single writer:
     * papers/... and attempts/... Never use it on users, courses, questions, exams or results.
     */
    public static void replaceAll(Path file, List<String> lines) throws IOException {
        withLock(file, () -> {
            writeUnlocked(file, lines);
            return null;
        });
    }

    /** Joins fields into one line. A | or a line break inside a field is stored as a code. */
    public static String join(String... fields) {
        List<String> safe = new ArrayList<>();
        for (String f : fields) {
            safe.add(f.replace("%", "%25").replace("|", "%7C").replace("\r", "%0D").replace("\n", "%0A"));
        }
        return String.join("|", safe);
    }

    /** The reverse of join(). Empty fields at the end are kept. */
    public static String[] split(String line) {
        String[] fields = line.split("\\|", -1);
        for (int i = 0; i < fields.length; i++) {
            fields[i] = fields[i].replace("%0A", "\n").replace("%0D", "\r").replace("%7C", "|").replace("%25", "%");
        }
        return fields;
    }

    private static String idOf(String line) {
        int bar = line.indexOf('|');
        return bar < 0 ? line : line.substring(0, bar);
    }

    /**
     * synchronized stops two threads of this window; FileLock stops other windows.
     * Both are needed, because a FileLock is held by the whole program, not by a thread.
     * The lock is taken on a separate .lock file so that Windows still lets us replace the data file.
     */
    private static synchronized <T> T withLock(Path file, LockedWork<T> work) throws IOException {
        Files.createDirectories(file.toAbsolutePath().getParent());
        Path lockFile = file.resolveSibling(file.getFileName() + ".lock");
        try (FileChannel channel = FileChannel.open(lockFile, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
             FileLock lock = channel.lock()) {                 // waits until the other window finishes
            return work.run();
        }
    }

    private static List<String> readUnlocked(Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        if (!Files.exists(file)) {
            return lines;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file.toFile(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (!line.isBlank()) {
                    lines.add(line);
                }
            }
        }
        return lines;
    }

    /** Writes a temporary file first, then swaps it in, so a crash never leaves half a file. */
    private static void writeUnlocked(Path file, List<String> lines) throws IOException {
        Path temp = file.resolveSibling(file.getFileName() + ".tmp");
        try (BufferedWriter out = new BufferedWriter(new FileWriter(temp.toFile(), StandardCharsets.UTF_8))) {
            for (String line : lines) {
                out.write(line);
                out.write("\n");
            }
        }
        Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
    }
}
