import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaInfoMoneda {
    // La API key se lee de la variable de entorno EXCHANGE_RATE_API_KEY
    // para no guardarla en el código fuente.
    private static final String API_KEY = System.getenv("EXCHANGE_RATE_API_KEY");

    public Conversor buscaMoneda(String denominacionBase){
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new IllegalStateException(
                    "Falta la variable de entorno EXCHANGE_RATE_API_KEY. " +
                    "Consigue una key gratis en https://www.exchangerate-api.com");
        }
        URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + denominacionBase);
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccion)
                .build();


        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Conversor.class);
        } catch (Exception e) {
            throw new RuntimeException("No se pudo realizar la conversión");
        }

    }
}
