package com.example.project.dto;

import java.time.Instant;
import lombok.Data;

@Data
public class GuardianDTO {

    private Long id;
    private String displayName;
    private String email;
    private String notificationEmail;
    private Instant createdAt;
}
