package com.example.project.dto;

import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SummaryRequestResponse {

    private String requestId;
    private String status;
    private String message;
    private String estimatedTime;
    private LocalDateTime requestedAt = LocalDateTime.now();
    private List<String> features;

    public SummaryRequestResponse(
        String requestId,
        String status,
        String message,
        String estimatedTime
    ) {
        this(requestId, status, message, estimatedTime, null);
    }
}
