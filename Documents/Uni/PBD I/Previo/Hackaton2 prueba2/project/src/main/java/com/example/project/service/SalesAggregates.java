package com.example.project.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SalesAggregates {

    private int totalUnits;
    private BigDecimal totalRevenue;
    private String topSku;
    private String topBranch;
    private LocalDate from;
    private LocalDate to;
    private String branchFilter;

    public static SalesAggregates empty(
        LocalDate from,
        LocalDate to,
        String branch
    ) {
        return new SalesAggregates(
            0,
            BigDecimal.ZERO,
            "N/A",
            branch != null ? branch : "N/A",
            from,
            to,
            branch
        );
    }
}
