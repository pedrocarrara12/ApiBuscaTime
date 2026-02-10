import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;



public class ApiHTTpClient {
    private final String url=
            "https://www.thesportsdb.com/api/v1/json/123/searchteams.php?t=";
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public ApiHTTpClient() {
    }
    public String httpClient(String time) {
        try {
            String timeFormatado =
                    URLEncoder.encode(time, StandardCharsets.UTF_8);

            String urlFinal = url + timeFormatado;
            System.out.println("URL FINAL = " + urlFinal);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlFinal))
                    .header("User-Agent", "Mozilla/5.0")
                    .GET()
                    .build();

            HttpResponse<String> response =
                    httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();

        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Erro ao chamar API", e);
        }
    }

}
