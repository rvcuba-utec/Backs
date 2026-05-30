package com.example.project.events;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReportRequestedEvent {

    private String requestId;
    private LocalDate from;
    private LocalDate to;
    private String branch; // null = todas las sucursales
    private String emailTo;
}
