package vigil.storage;

import vigil.util.IdGenerator;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Plays the part of one open window. TwoWindowTest starts it as a separate program.
 * Arguments: mode, results file, name, count.
 */
public class WindowProcess {

    public static void main(String[] args) throws Exception {
        Path results = Path.of(args[1]);
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        switch (args[0]) {
            case "save-everything-on-close" -> {              // the design in the declaration
                List<String> copyFromStartUp = Files.readAllLines(results);
                say("loaded");
                in.readLine();                                // the window stays open until told to close
                Files.write(results, copyFromStartUp);
            }
            case "save-one-record" -> {                       // the fixed design
                FileHandler.readLines(results);
                say("loaded");
                in.readLine();
                FileHandler.upsert(results, FileHandler.join(args[2], "saved on close"));
            }
            case "save-many" -> {
                say("loaded");
                in.readLine();
                for (int i = 0; i < Integer.parseInt(args[3]); i++) {
                    FileHandler.upsert(results, FileHandler.join(args[2] + "-" + i, "10"));
                }
            }
            case "make-ids" -> {
                for (int i = 0; i < Integer.parseInt(args[3]); i++) {
                    FileHandler.upsert(results, FileHandler.join(IdGenerator.nextId("Q"), args[2]));
                }
                say("loaded");
                in.readLine();
            }
            default -> throw new IllegalArgumentException(args[0]);
        }
    }

    private static void say(String word) {
        System.out.println(word);
        System.out.flush();
    }
}
