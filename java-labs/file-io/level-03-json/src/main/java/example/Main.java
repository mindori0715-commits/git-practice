package example;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class Main {
    public static void main(String[] args) throws IOException {
        Path dir = Path.of("data");
        Files.createDirectories(dir);
        Path file = dir.resolve("students.json");
        JsonStore store = new JsonStore();
        store.save(file, java.util.List.of(new Student("001", "김학생", 90)));
        System.out.println(store.load(file));
    }
}
