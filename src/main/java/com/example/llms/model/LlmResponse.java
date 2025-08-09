package com.example.llms.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LlmResponse {
    private String provider;
    private String model;
    private String prompt;
    private String response;
    private Long processingTimeMs;
    private LocalDateTime timestamp;
    private String error;

    public LlmResponse(String provider, String model, String prompt, String response, Long processingTimeMs) {
        this.provider = provider;
        this.model = model;
        this.prompt = prompt;
        this.response = response;
        this.processingTimeMs = processingTimeMs;
        this.timestamp = LocalDateTime.now();
    }

    public static LlmResponse error(String provider, String model, String prompt, String error) {
        LlmResponse response = new LlmResponse();
        response.setProvider(provider);
        response.setModel(model);
        response.setPrompt(prompt);
        response.setError(error);
        response.setTimestamp(LocalDateTime.now());
        return response;
    }
}
