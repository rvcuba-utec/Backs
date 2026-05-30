package com.example.project.dto;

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
    private LocalDateTime createdAt;
    private BigDecimal total;
    private String status;
    private String userName;
}
