package com.example.project.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class SectorDTO {

    private Long id;
    private String sectorCode;
    private String climate; // nombre del enum
    private Integer capacity;
    private Integer currentLoad;
    private Integer stabilityLevel;
    private Instant createdAt;
}
