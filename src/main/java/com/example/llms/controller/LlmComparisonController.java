package com.example.llms.controller;

import com.example.llms.model.LlmResponse;
import com.example.llms.service.LlmComparisonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/llm")
public class LlmComparisonController {

    private final LlmComparisonService llmComparisonService;

    public LlmComparisonController(LlmComparisonService llmComparisonService) {
        this.llmComparisonService = llmComparisonService;
    }

    @PostMapping("/compare")
    public ResponseEntity<?> compareResponses(@RequestParam String prompt) {
        try {
            // Get responses from all LLM services
            List<LlmResponse> responses = llmComparisonService.compareResponses(prompt);
            
            // Generate markdown report
            String markdownReport = llmComparisonService.generateMarkdownReport(responses);
            
            // Save the report to a file
            String reportPath = llmComparisonService.saveReport(markdownReport);
            
            // Return the responses and report path
            return ResponseEntity.ok(
                new ComparisonResult(responses, "Report saved to: " + reportPath)
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body("Error processing request: " + e.getMessage());
        }
    }
    
    @GetMapping("/providers")
    public ResponseEntity<List<String>> getAvailableProviders() {
        return ResponseEntity.ok(
            List.of("OpenAI", "Anthropic", "HuggingFace")
        );
    }
    
    // Helper record for the response
    private record ComparisonResult(List<LlmResponse> responses, String reportPath) {}
}
