package org.elevate.elevategui.common.backend;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class HttpClientController {

    HttpClient httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).build();
    ObjectMapper objectMapper = new ObjectMapper();

    public HttpClientController() {
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public <T> ApiResponse<T> GET(ApiRequest<?> request, Class<T> type) {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080" + request.getPath()))
                .header("Session-Key", "072cc50c-fb78-4ad0-9b2c-a2c8c0c0b546")
                .GET()
                .build();

        return sendRequest(httpRequest, type);
    }

    public <T> ApiResponse<List<T>> GETList(ApiRequest<?> request, Class<T> type) {
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080" + request.getPath()))
                .header("Session-Key", "072cc50c-fb78-4ad0-9b2c-a2c8c0c0b546")
                .GET()
                .build();

        return sendListRequest(httpRequest, type);
    }

    public <T> ApiResponse<T> POST(ApiRequest<?> request, Class<T> type) {
        try {
            String requestBody = objectMapper.writeValueAsString(request.getData());

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080" + request.getPath()))
                    .header("Session-Key", "072cc50c-fb78-4ad0-9b2c-a2c8c0c0b546")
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
                .header("Session-Key", "072cc50c-fb78-4ad0-9b2c-a2c8c0c0b546")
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

    private <T> ApiResponse<List<T>> sendListRequest(HttpRequest httpRequest, Class<T> type) {
        try {
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(
                    response.body(),
                    objectMapper.getTypeFactory().constructParametricType(ApiResponse.class, 
                        objectMapper.getTypeFactory().constructCollectionType(List.class, type))
            );
        } catch (Exception e) {
            throw new RuntimeException("HTTP request failed", e);
        }
    }
}
