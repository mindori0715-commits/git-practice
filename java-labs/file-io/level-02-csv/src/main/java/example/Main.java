package example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class Main {
    public static void main(String[] args) throws IOException {
        Path dir = Path.of("data");
        Files.createDirectories(dir);
        Path file = dir.resolve("students.csv");
        CsvStore store = new CsvStore();
        store.save(file, java.util.List.of(new Student("001", "김학생", 90), new Student("002", "Lee", 80)));
        System.out.println(store.load(file));
    }
}
