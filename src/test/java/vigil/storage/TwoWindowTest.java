package vigil.storage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.io.TempDir;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Starts real separate Java programs, because the bug cannot appear inside one program. */
@Timeout(120)
class TwoWindowTest {

    private static final String AYESHA_NEW = "E1-ayesha|18";
    private static final String AYESHA_OLD = "E1-ayesha|0";

    @TempDir
    Path folder;
    private Path results;

    @BeforeEach
    void ayeshaHasNoMarksYet() throws Exception {
        results = folder.resolve("results.txt");
        Files.write(results, List.of(AYESHA_OLD));
    }

    @Test
    void theDeclaredDesignErasesMarks() throws Exception {
        Window student = new Window("save-everything-on-close", "student", 0);
        student.waitUntilLoaded();
        Files.write(results, List.of(AYESHA_NEW));            // the teacher's window saves 18
        student.finish();                                     // the student's window closes last

        assertEquals(List.of(AYESHA_OLD), Files.readAllLines(results), "18 should have been erased");
    }

    @Test
    void theFixedDesignKeepsMarks() throws Exception {
        Window other = new Window("save-one-record", "E1-babul", 0);
        other.waitUntilLoaded();
        FileHandler.upsert(results, AYESHA_NEW);
        other.finish();

        List<String> lines = FileHandler.readLines(results);
        assertTrue(lines.contains(AYESHA_NEW), "Ayesha's 18 was lost: " + lines);
        assertTrue(lines.contains("E1-babul|saved on close"), "the other record was lost: " + lines);
        assertEquals(2, lines.size());
    }

    @Test
    void twoWindowsSavingAtTheSameMomentLoseNothing() throws Exception {
        Window a = new Window("save-many", "A", 200);
        Window b = new Window("save-many", "B", 200);
        a.waitUntilLoaded();
        b.waitUntilLoaded();
        a.letGo();
        b.letGo();
        a.finish();
        b.finish();

        assertEquals(401, FileHandler.readLines(results).size(), "200 + 200 + Ayesha");
        assertFalse(Files.exists(folder.resolve("results.txt.tmp")));
    }

    @Test
    void twoWindowsNeverMakeTheSameId() throws Exception {
        Files.delete(results);
        Window a = new Window("make-ids", "A", 20);
        Window b = new Window("make-ids", "B", 20);
        a.waitUntilLoaded();
        b.waitUntilLoaded();
        a.finish();
        b.finish();

        Set<String> ids = new HashSet<>();
        for (String line : FileHandler.readLines(results)) {
            ids.add(FileHandler.split(line)[0]);
        }
        assertEquals(40, ids.size());
    }

    /** A second program running WindowProcess. */
    private class Window {
        private final Process process;
        private final BufferedReader out;

        Window(String mode, String name, int count) throws Exception {
            String classPath = folderOf(WindowProcess.class) + File.pathSeparator + folderOf(FileHandler.class);
            process = new ProcessBuilder(
                    Path.of(System.getProperty("java.home"), "bin", "java").toString(),
                    "-cp", classPath, WindowProcess.class.getName(),
                    mode, results.toString(), name, String.valueOf(count))
                    .redirectError(ProcessBuilder.Redirect.INHERIT)
                    .start();
            out = new BufferedReader(new InputStreamReader(process.getInputStream()));
        }

        void waitUntilLoaded() throws Exception {
            assertEquals("loaded", out.readLine());
        }

        void letGo() throws Exception {
            process.getOutputStream().write('\n');
            process.getOutputStream().flush();
        }

        void finish() throws Exception {
            process.getOutputStream().close();                // end of input also means "close the window"
            assertEquals(0, process.waitFor(), "the other window crashed");
        }

        private String folderOf(Class<?> type) throws Exception {
            return Path.of(type.getProtectionDomain().getCodeSource().getLocation().toURI()).toString();
        }
    }
}
