package com.example.project.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SummaryResponse {

    private String requestId;
    private String status;
    private String message;
    private String estimatedTime;
    private LocalDateTime requestedAt;
}
