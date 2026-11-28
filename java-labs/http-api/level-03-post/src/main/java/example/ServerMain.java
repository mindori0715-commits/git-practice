package example;
public class ServerMain {
    public static void main(String[] args) throws Exception {
        try (StudentServer server = new StudentServer(8080)) {
            System.out.println("Server: " + server.baseUri());
            new java.util.concurrent.CountDownLatch(1).await();
        }
    }
}
