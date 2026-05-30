package com.example.project.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class TropelDTO {

    private Long id;
    private String name;
    private String species; // nombre del enum
    private String vitalState; // nombre del enum
    private Integer energyLevel;
    private Integer chaosIndex;
    private Integer mutationStage;
    private Long sectorId;
    private Long guardianId;
    private Instant createdAt;
    private Instant updatedAt;
}
