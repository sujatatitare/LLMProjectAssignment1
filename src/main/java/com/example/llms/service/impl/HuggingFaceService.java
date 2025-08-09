package com.example.llms.service.impl;

import com.example.llms.config.HuggingFaceConfig;
import com.example.llms.model.LlmResponse;
import com.example.llms.service.LlmService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.Instant;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class HuggingFaceService implements LlmService {
    private final HuggingFaceConfig config;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final String API_URL = "https://api-inference.huggingface.co/models/";

    @Override
    public String getProviderName() {
        return "Hugging Face";
    }

    @Override
    public LlmResponse generateResponse(String prompt) {
        Instant start = Instant.now();
        try {
            // Prepare headers
            HttpHeaders headers = new HttpHeaders();
            headers.setBearerAuth(config.getApiKey());
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));

            // Prepare request body
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("inputs", prompt);
            requestBody.put("options", Map.of("wait_for_model", true));

            // Create request entity
            HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(requestBody, headers);

            // Make the API call
            String url = API_URL + config.getModel();
            ResponseEntity<String> responseEntity = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    requestEntity,
                    String.class
            );

            if (responseEntity.getStatusCode() == HttpStatus.OK) {
                String response = responseEntity.getBody();
                long processingTime = Duration.between(start, Instant.now()).toMillis();
                return new LlmResponse(
                        getProviderName(),
                        config.getModel(),
                        prompt,
                        response != null ? response.trim() : "No response content",
                        processingTime
                );
            } else {
                throw new RuntimeException("API request failed with status: " + responseEntity.getStatusCode());
            }
        } catch (Exception e) {
            log.error("Error generating response from Hugging Face: {}", e.getMessage(), e);
            return LlmResponse.error(
                    getProviderName(),
                    config.getModel(),
                    prompt,
                    "Error: " + e.getMessage()
            );
        }
    }
}
