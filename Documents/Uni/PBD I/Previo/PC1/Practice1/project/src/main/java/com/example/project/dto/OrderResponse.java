package com.example.project.dto;

import com.example.project.enums.Status;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class OrderResponse {

    private Long id;

    private String description;

    private BigDecimal totalAmount;

    private LocalDateTime createdAt;

    private Status status;
}
