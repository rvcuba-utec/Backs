package com.example.project.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class SummaryRequest {

    private LocalDate from;
    private LocalDate to;
    private String branch; // Opcional para CENTRAL, ignorado para BRANCH
    private String emailTo; // Obligatorio
}
