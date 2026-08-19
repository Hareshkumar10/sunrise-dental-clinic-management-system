package com.hareshkumar.sunrisedental.ui.auth;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class AuthenticationClient {
    private final HttpClient httpClient;
    private final ObjectMapper mapper;
    private final URI loginUri;

    public AuthenticationClient() {
        this(HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5)).build(),
                new ObjectMapper(), resolveApiBase());
    }

    AuthenticationClient(HttpClient httpClient, ObjectMapper mapper, URI apiBase) {
        this.httpClient = httpClient;
        this.mapper = mapper;
        this.loginUri = apiBase.resolve("/api/auth/login");
    }

    public CompletableFuture<LoginResult> login(String identifier, char[] password) {
        try {
            String payload = mapper.writeValueAsString(Map.of(
                    "identifier", identifier,
                    "password", new String(password)));
            HttpRequest request = HttpRequest.newBuilder(loginUri)
                    .timeout(Duration.ofSeconds(10))
                    .header("Content-Type", "application/json")
                    .header("User-Agent", "Sunrise-Dental-Desktop/1.0")
                    .POST(HttpRequest.BodyPublishers.ofString(payload))
                    .build();
            return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenApply(this::toLoginResult);
        } catch (IOException exception) {
            return CompletableFuture.failedFuture(new AuthenticationClientException(
                    "Could not prepare the login request.", exception));
        } finally {
            java.util.Arrays.fill(password, '\0');
        }
    }

    private LoginResult toLoginResult(HttpResponse<String> response) {
        try {
            JsonNode body = mapper.readTree(response.body());
            if (response.statusCode() != 200) {
                String message = body.path("message").asText("Login was not accepted.");
                throw new AuthenticationClientException(message);
            }
            return mapper.treeToValue(body, LoginResult.class);
        } catch (IOException exception) {
            throw new AuthenticationClientException("The server returned an invalid response.", exception);
        }
    }

    private static URI resolveApiBase() {
        String configured = System.getProperty("sunrise.api.url",
                System.getenv().getOrDefault("SUNRISE_API_URL", "http://localhost:8080"));
        return URI.create(configured);
    }
}
