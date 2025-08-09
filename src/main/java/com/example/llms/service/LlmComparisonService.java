package com.example.llms.service;

import com.example.llms.config.ReportConfig;
import com.example.llms.model.LlmResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.commonmark.node.*;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.stream.Collectors;

@Slf4j
@Service

public class LlmComparisonService {

    private final List<LlmService> llmServices;
    private final ReportConfig reportConfig;

    public LlmComparisonService(List<LlmService> llmServices, ReportConfig reportConfig) {
        this.llmServices = llmServices;
        this.reportConfig = reportConfig;
    }

    public List<LlmResponse> compareResponses(String prompt) {
        List<CompletableFuture<LlmResponse>> futures = llmServices.stream()
                .map(service -> generateResponseAsync(service, prompt))
                .collect(Collectors.toList());

        return futures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
    }

    @Async
    public CompletableFuture<LlmResponse> generateResponseAsync(LlmService service, String prompt) {
        return CompletableFuture.completedFuture(service.generateResponse(prompt));
    }

    public String generateMarkdownReport(List<LlmResponse> responses) {
        StringBuilder markdown = new StringBuilder();
        
        // Add title and timestamp
        markdown.append("# LLM Response Comparison Report\n\n");
        markdown.append("Generated on: ").append(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)).append("\n\n");
        
        // Add prompt
        if (!responses.isEmpty()) {
            markdown.append("## Prompt\n\n").append(responses.get(0).getPrompt()).append("\n\n");
        }
        
        // Add responses
        markdown.append("## Responses\n\n");
        for (LlmResponse response : responses) {
            markdown.append("### ").append(response.getProvider()).append(" (").append(response.getModel()).append(")\n");
            markdown.append("**Processing Time:** ").append(response.getProcessingTimeMs()).append(" ms\n\n");
            
            if (response.getError() != null) {
                markdown.append("```error\n").append(response.getError()).append("\n```\n\n");
            } else {
                markdown.append("```\n").append(response.getResponse()).append("\n```\n\n");
            }
        }
        
        return markdown.toString();
    }
    
    public String saveReport(String markdown) throws IOException {
        // Ensure the reports directory exists
        Path reportsDir = Paths.get(reportConfig.getOutputDir());
        if (!Files.exists(reportsDir)) {
            Files.createDirectories(reportsDir);
        }
        
        // Create a filename with timestamp
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String filename = reportConfig.getFilenamePrefix() + timestamp + ".md";
        Path filePath = reportsDir.resolve(filename);
        
        // Write the markdown to file
        Files.writeString(filePath, markdown);
        return filePath.toString();
    }
}
