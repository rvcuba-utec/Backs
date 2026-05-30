package com.example.project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import lombok.Data;

@Data
public class SummaryRequest {

    private LocalDate from; // opcional, si no se envía se toma última semana
    private LocalDate to;

    private String branch; // para CENTRAL puede ser null (todas), para BRANCH se fuerza su sucursal

    @Email(message = "Email inválido")
    @NotBlank(message = "El email del destinatario es obligatorio")
    private String emailTo;
}
