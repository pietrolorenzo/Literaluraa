package br.com.alura.Literalura.Model;

import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Component
public class BookApiClient {

    private final HttpClient client = HttpClient.newHttpClient();

    public String buscarLivros(String termo) {
        try {
            String url = "https://gutendex.com/books?search=" +
                    URLEncoder.encode(termo, StandardCharsets.UTF_8);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            return response.body();

        } catch (Exception e) {
            throw new RuntimeException("Erro ao chamar a API", e);
        }
    }
}
