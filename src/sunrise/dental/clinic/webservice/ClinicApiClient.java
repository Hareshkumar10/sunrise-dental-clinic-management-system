package sunrise.dental.clinic.webservice;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

/** Allows another Java process to call the clinic REST service. */
public final class ClinicApiClient {

    private final String baseUrl;
    private final String apiKey;
    private final HttpClient client = HttpClient.newHttpClient();

    public ClinicApiClient(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl.endsWith("/")
                ? baseUrl.substring(0, baseUrl.length() - 1)
                : baseUrl;
        this.apiKey = apiKey;
    }

    public String health() throws IOException, InterruptedException {
        return get("/api/health", false);
    }

    public String findAppointment(String appointmentNumber)
            throws IOException, InterruptedException {
        String encoded = URLEncoder.encode(appointmentNumber, StandardCharsets.UTF_8);
        return get("/api/appointments?number=" + encoded, true);
    }

    private String get(String path, boolean includeKey) throws IOException, InterruptedException {
        HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(baseUrl + path)).GET();
        if (includeKey) {
            request.header("X-API-Key", apiKey);
        }
        HttpResponse<String> response =
                client.send(request.build(), HttpResponse.BodyHandlers.ofString());
        if (response.statusCode() >= 400) {
            throw new IOException("Web service returned HTTP " + response.statusCode()
                    + ": " + response.body());
        }
        return response.body();
    }
}
