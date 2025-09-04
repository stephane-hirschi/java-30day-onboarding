package app;

public class HttpJsonApp {
    public static void main(String[] args) {
        var client = java.net.http.HttpClient.newHttpClient();
var req = java.net.http.HttpRequest.newBuilder(java.net.URI.create("https://httpbin.org/json")).build();
var res = client.send(req, java.net.http.HttpResponse.BodyHandlers.ofString());
System.out.println(res.statusCode());
System.out.println(res.body().substring(0, Math.min(200, res.body().length())));

    }
}
