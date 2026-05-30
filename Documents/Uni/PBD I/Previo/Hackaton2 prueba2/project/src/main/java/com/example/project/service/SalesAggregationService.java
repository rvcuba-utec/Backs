package com.example.project.service;

import com.example.project.model.Sale;
import com.example.project.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class SalesAggregationService {

    private final SaleRepository saleRepository;

    public SalesAggregationService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public SalesAggregates calculateAggregates(
        LocalDate from,
        LocalDate to,
        String branchFilter
    ) {
        List<Sale> sales = (branchFilter != null)
            ? saleRepository.findByBranchAndSoldAtBetween(
                  branchFilter,
                  from,
                  to
              )
            : saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(from, to);

        if (sales.isEmpty()) {
            return SalesAggregates.empty(from, to, branchFilter);
        }

        int totalUnits = sales.stream().mapToInt(Sale::getUnits).sum();
        BigDecimal totalRevenue = sales
            .stream()
            .map(s -> s.getPrice().multiply(BigDecimal.valueOf(s.getUnits())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        String topSku = getTopSku(sales);
        String topBranch =
            branchFilter != null ? branchFilter : getTopBranch(sales);

        return new SalesAggregates(
            totalUnits,
            totalRevenue,
            topSku,
            topBranch,
            from,
            to,
            branchFilter
        );
    }

    private String getTopSku(List<Sale> sales) {
        return sales
            .stream()
            .collect(
                Collectors.groupingBy(
                    Sale::getSku,
                    Collectors.summingInt(Sale::getUnits)
                )
            )
            .entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("N/A");
    }

    private String getTopBranch(List<Sale> sales) {
        return sales
            .stream()
            .collect(
                Collectors.groupingBy(
                    Sale::getBranch,
                    Collectors.summingInt(Sale::getUnits)
                )
            )
            .entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("N/A");
    }
}
