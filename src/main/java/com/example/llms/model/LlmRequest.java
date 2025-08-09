package com.example.llms.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LlmRequest {
    private String prompt;
    private String model;
    private Double temperature;
    private Integer maxTokens;
}
