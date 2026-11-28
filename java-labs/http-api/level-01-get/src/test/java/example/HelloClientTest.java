package example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class HelloClientTest {
    @Test void getHello() throws Exception {
        try (StudentServer server = new StudentServer(0)) {
            assertEquals("Hello, HTTP!", new HelloClient().get(server.baseUri().resolve("/hello")));
        }
    }
}
