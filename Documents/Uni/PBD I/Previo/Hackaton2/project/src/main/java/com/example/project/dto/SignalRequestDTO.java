package com.example.project.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignalRequestDTO {

    @NotNull
    private Long tropelId;

    @NotNull
    private Long guardianId;

    @NotBlank
    private String senderTag;

    @NotBlank
    @Size(min = 10)
    private String rawContent;
}
