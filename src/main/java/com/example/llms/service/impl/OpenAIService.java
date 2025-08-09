package com.example.llms.service.impl;

import com.example.llms.config.OpenAIConfig;
import com.example.llms.model.LlmResponse;
import com.example.llms.service.LlmService;
import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class OpenAIService implements LlmService {
    private final OpenAIConfig config;
    private OpenAiService openAiService;

    @Override
    public String getProviderName() {
        return "OpenAI";
    }

    @Override
    public LlmResponse generateResponse(String prompt) {
        Instant start = Instant.now();
        try {
            if (openAiService == null) {
                openAiService = new OpenAiService(config.getApiKey(), Duration.ofSeconds(60));
            }

            CompletionRequest completionRequest = CompletionRequest.builder()
                    .model(config.getModel())
                    .prompt(prompt)
                    .temperature(config.getTemperature())
                    .maxTokens(config.getMaxTokens())
                    .build();

            String response = openAiService.createCompletion(completionRequest)
                    .getChoices()
                    .get(0)
                    .getText()
                    .trim();

            long processingTime = Duration.between(start, Instant.now()).toMillis();
            return new LlmResponse(
                    getProviderName(),
                    config.getModel(),
                    prompt,
                    response,
                    processingTime
            );
        } catch (Exception e) {
            log.error("Error generating response from OpenAI: {}", e.getMessage(), e);
            return LlmResponse.error(
                    getProviderName(),
                    config.getModel(),
                    prompt,
                    "Error: " + e.getMessage()
            );
        }
    }
}
