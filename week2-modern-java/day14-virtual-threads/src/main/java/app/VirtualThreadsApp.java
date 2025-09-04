package app;

public class VirtualThreadsApp {
    public static void main(String[] args) {
        try (var scope = java.util.concurrent.StructuredTaskScope.ShutdownOnFailure.open()) {
    var f1 = scope.fork(() -> java.net.URI.create("https://example.com").toString());
    var f2 = scope.fork(() -> "done");
    scope.join();
    System.out.println(f1.get() + " " + f2.get());
}
    }
}
