package com.example.llms.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "huggingface")
@Getter
@Setter
public class HuggingFaceConfig {
    private String apiKey;
    private String model;
}
