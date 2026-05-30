package com.example.project.dto;

import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErrorResponse {

    String status;
    String message;
    Instant timestamp;
    String path;
}
