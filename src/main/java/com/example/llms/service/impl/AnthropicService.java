package com.example.llms.service.impl;

import com.anthropic.sdk.Anthropic;
import com.anthropic.sdk.api.AnthropicApi;
import com.anthropic.sdk.api.models.Message;
import com.anthropic.sdk.api.models.MessageRequest;
import com.example.llms.config.AnthropicConfig;
import com.example.llms.model.LlmResponse;
import com.example.llms.service.LlmService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Slf4j
@Service
@RequiredArgsConstructor
public class AnthropicService implements LlmService {
    private final AnthropicConfig config;
    private AnthropicApi anthropicApi;

    @Override
    public String getProviderName() {
        return "Anthropic";
    }

    @Override
    public LlmResponse generateResponse(String prompt) {
        Instant start = Instant.now();
        try {
            if (anthropicApi == null) {
                anthropicApi = new Anthropic(config.getApiKey())
                        .withTimeout(Duration.ofSeconds(60));
            }

            MessageRequest request = MessageRequest.builder()
                    .model(config.getModel())
                    .maxTokens(config.getMaxTokens())
                    .temperature((float) config.getTemperature())
                    .messages(Message.builder()
                            .role("user")
                            .content(prompt)
                            .build())
                    .build();

            String response = anthropicApi.messages().create(request)
                    .getContent()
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
            log.error("Error generating response from Anthropic: {}", e.getMessage(), e);
            return LlmResponse.error(
                    getProviderName(),
                    config.getModel(),
                    prompt,
                    "Error: " + e.getMessage()
            );
        }
    }
}
