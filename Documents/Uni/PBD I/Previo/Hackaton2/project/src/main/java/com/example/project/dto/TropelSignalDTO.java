package com.example.project.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class TropelSignalDTO {

    private Long id;
    private Long tropelId;
    private String tropelName;
    private Long guardianId;
    private String senderTag;
    private String rawContent;
    private String signalType;
    private String severity;
    private String assignedUnit;
    private String recommendedAction;
    private String status;
    private String personalityNote;
    private Instant createdAt;
    private Instant updatedAt;
}
