package org.elevate.elevategui.common.backend;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpClientController {

    HttpClient httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).build();
    ObjectMapper objectMapper = new ObjectMapper();

    public <T> ApiResponse<T> GET(ApiRequest<?> request, Class<T> type) {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080" + request.getPath()))
                .header("Session-Key", SessionManager.getSessionKey())
                .GET()
                .build();

        return sendRequest(httpRequest, type);
    }

    public <T> ApiResponse<T> POST(ApiRequest<?> request, Class<T> type) {
        try {
            String requestBody = objectMapper.writeValueAsString(request.getData());

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080" + request.getPath()))
                    .header("Session-Key", SessionManager.getSessionKey())
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            return sendRequest(httpRequest, type);

        } catch (Exception e) {
            throw new RuntimeException("POST request failed", e);
        }
    }
    public <T> ApiResponse<T> PUT(ApiRequest<?> request, Class<T> type) {
        try {
            String requestBody = objectMapper.writeValueAsString(request.getData());

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080" + request.getPath()))
                    .header("Session-Key", SessionManager.getSessionKey())
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            return sendRequest(httpRequest, type);

        } catch (Exception e) {
            throw new RuntimeException("PUT request failed", e);
        }
    }

    public <T> ApiResponse<T> DELETE(ApiRequest<?> request, Class<T> type) {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080" + request.getPath()))
                .header("Session-Key", SessionManager.getSessionKey())
                .DELETE()
                .build();

        return sendRequest(httpRequest, type);
    }

    private <T> ApiResponse<T> sendRequest(HttpRequest httpRequest, Class<T> type) {
        try {
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(
                    response.body(),
                    objectMapper.getTypeFactory().constructParametricType(ApiResponse.class, type)
            );
        } catch (Exception e) {
            throw new RuntimeException("HTTP request failed", e);
        }
    }
}
