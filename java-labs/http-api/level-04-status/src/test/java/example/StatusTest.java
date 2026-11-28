package example;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class StatusTest {
    @Test void malformedJsonReturns400() throws Exception {
        try (StudentServer server = new StudentServer(0); HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder(server.baseUri().resolve("/api/students"))
                .timeout(Duration.ofSeconds(3)).header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString("{broken")).build();
            assertEquals(400, client.send(request, HttpResponse.BodyHandlers.ofString()).statusCode());
        }
    }
    @Test void duplicateReturns409() throws Exception {
        try (StudentServer server = new StudentServer(0);
             StudentApi api = new StudentApi(server.baseUri(), Duration.ofSeconds(3))) {
            var error = assertThrows(java.io.IOException.class, () -> api.create(new Student("001", "Kim", 80)));
            assertEquals("HTTP 409", error.getMessage());
        }
    }
    @Test void unknownRouteReturns404() throws Exception {
        try (StudentServer server = new StudentServer(0); HttpClient client = HttpClient.newHttpClient()) {
            var request = HttpRequest.newBuilder(server.baseUri().resolve("/missing"))
                .timeout(Duration.ofSeconds(3)).GET().build();
            assertEquals(404, client.send(request, HttpResponse.BodyHandlers.ofString()).statusCode());
        }
    }
}
