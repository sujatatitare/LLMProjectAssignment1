package com.example.llms.service;

import com.example.llms.model.LlmResponse;

public interface LlmService {
    String getProviderName();
    LlmResponse generateResponse(String prompt);
}
