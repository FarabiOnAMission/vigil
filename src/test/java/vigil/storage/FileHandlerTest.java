package vigil.storage;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FileHandlerTest {

    @TempDir
    Path folder;

    @Test
    void aBarOrLineBreakInAQuestionSurvives() {
        String[] fields = {"Q-1", "What does a | b mean?\nPick one.", "100%7C", ""};
        assertArrayEquals(fields, FileHandler.split(FileHandler.join(fields)));
    }

    @Test
    void upsertReplacesOnlyItsOwnRecord() throws Exception {
        Path file = folder.resolve("results.txt");
        FileHandler.upsert(file, "R1|10");
        FileHandler.upsert(file, "R2|20");
        FileHandler.upsert(file, "R1|15");
        assertEquals(List.of("R1|15", "R2|20"), FileHandler.readLines(file));
    }

    @Test
    void removeDeletesOnlyItsOwnRecord() throws Exception {
        Path file = folder.resolve("results.txt");
        FileHandler.replaceAll(file, List.of("R1|10", "R2|20"));
        FileHandler.remove(file, "R1");
        assertEquals(List.of("R2|20"), FileHandler.readLines(file));
    }
}
