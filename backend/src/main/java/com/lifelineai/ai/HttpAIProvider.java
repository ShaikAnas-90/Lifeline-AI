package com.lifelineai.ai;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class HttpAIProvider implements AIProvider {

    private final String baseUrl;
    private final String apiKey;
    private final HttpClient client;

    public HttpAIProvider(String baseUrl, String apiKey) {
        this.baseUrl = baseUrl;
        this.apiKey = apiKey;
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    }

    @Override
    public String chat(String conversationId, String message) {
        try {
            String payload = String.format("{\"conversationId\":\"%s\",\"message\":\"%s\"}", escape(conversationId), escape(message));
            HttpRequest.Builder rb = HttpRequest.newBuilder()
                    .uri(URI.create(baseUrl))
                    .timeout(Duration.ofSeconds(20))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(payload));

            if (apiKey != null && !apiKey.isEmpty()) {
                rb.header("Authorization", "Bearer " + apiKey);
            }

            HttpRequest req = rb.build();
            HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
            if (res.statusCode() >= 200 && res.statusCode() < 300) {
                return res.body();
            }
            return String.format("{\"error\":\"AI provider returned status %d\"}", res.statusCode());
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            return String.format("{\"error\":\"%s\"}", e.getMessage());
        }
    }

    private String escape(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }
}
