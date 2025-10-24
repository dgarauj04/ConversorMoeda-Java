import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {

   private static final String API_KEY = "fec2cd255ccd1531147d7dd1";
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";

    public String buscarTaxas(String moedaBase) throws IOException, InterruptedException {
        String url = BASE_URL + API_KEY + "/latest/" + moedaBase;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {
            return response.body();
        } else {
            throw new IOException("Erro ao buscar dados da API. Código de status: " + response.statusCode());
        }
    }
}