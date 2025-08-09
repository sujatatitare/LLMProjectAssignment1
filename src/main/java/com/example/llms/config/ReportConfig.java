package com.example.llms.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import lombok.Getter;
import lombok.Setter;

@Configuration
@ConfigurationProperties(prefix = "report")
@Getter
@Setter
public class ReportConfig {
    private String outputDir;
    private String filenamePrefix;
}
