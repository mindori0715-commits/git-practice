package example;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;
class CsvStoreTest {
    @Test void roundTrip(@TempDir Path dir) throws IOException {
        List<Student> students = List.of(new Student("001", "김학생", 90));
        Path file = dir.resolve("students.csv");
        CsvStore store = new CsvStore();
        store.save(file, students);
        assertEquals(students, store.load(file));
    }
}
