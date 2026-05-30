package com.example.project.dto;

import java.time.Instant;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CareResponseDTO {

    private Long id;
    private Long signalId;
    private String responseCode;
    private String description;
    private Instant createdAt;
}
