package example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
class InvalidDataTest {
    @Test void invalidCsv(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.csv");
        Files.writeString(file, "id,name,score\n001,Kim,abc\n");
        IOException error = assertThrows(IOException.class, () -> new CsvStore().load(file));
        assertTrue(error.getMessage().contains("line 2"));
    }
    @Test void invalidJson(@TempDir Path dir) throws IOException {
        Path file = dir.resolve("bad.json");
        Files.writeString(file, "[{\"id\":\"001\"}]");
        assertThrows(IOException.class, () -> new JsonStore().load(file));
    }
    @Test void invalidScore() {
        assertThrows(IllegalArgumentException.class, () -> new Student("001", "Kim", 101));
    }
}
