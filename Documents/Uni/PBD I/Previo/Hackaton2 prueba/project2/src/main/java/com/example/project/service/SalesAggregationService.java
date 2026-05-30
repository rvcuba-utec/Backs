package com.example.project.service;

import com.example.project.model.Sale;
import com.example.project.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalesAggregationService {

    @Autowired
    private SaleRepository saleRepository;

    /**
     * Calcula los agregados de ventas dado un rango de fechas y opcionalmente una sucursal.
     * Retorna un mapa con: totalUnits, totalRevenue, topSku, topBranch
     */
    public Map<String, Object> calculateAggregates(
        LocalDateTime from,
        LocalDateTime to,
        String branch
    ) {
        List<Sale> sales;

        if (branch != null && !branch.isEmpty()) {
            sales = saleRepository.findByBranchAndSoldAtBetween(
                branch,
                from,
                to
            );
        } else {
            sales = saleRepository.findBySoldAtBetween(from, to);
        }

        if (sales.isEmpty()) {
            return Map.of(
                "totalUnits",
                0,
                "totalRevenue",
                BigDecimal.ZERO,
                "topSku",
                "N/A",
                "topBranch",
                "N/A"
            );
        }

        int totalUnits = sales.stream().mapToInt(Sale::getUnits).sum();
        BigDecimal totalRevenue = sales
            .stream()
            .map(s -> s.getPrice().multiply(BigDecimal.valueOf(s.getUnits())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        // SKU más vendido por unidades (si hay empate, el primero alfabéticamente)
        Map<String, Integer> skuMap = new HashMap<>();
        for (Sale s : sales) {
            skuMap.merge(s.getSku(), s.getUnits(), Integer::sum);
        }
        String topSku = skuMap
            .entrySet()
            .stream()
            .max(Comparator.comparingInt(Map.Entry<String, Integer>::getValue))
            .map(Map.Entry::getKey)
            .orElse("N/A");

        // Sucursal con más unidades vendidas
        Map<String, Integer> branchMap = new HashMap<>();
        for (Sale s : sales) {
            branchMap.merge(s.getBranch(), s.getUnits(), Integer::sum);
        }
        String topBranch = branchMap
            .entrySet()
            .stream()
            .max(Comparator.comparingInt(Map.Entry<String, Integer>::getValue))
            .map(Map.Entry::getKey)
            .orElse("N/A");

        Map<String, Object> aggregates = new HashMap<>();
        aggregates.put("totalUnits", totalUnits);
        aggregates.put("totalRevenue", totalRevenue);
        aggregates.put("topSku", topSku);
        aggregates.put("topBranch", topBranch);
        return aggregates;
    }
}
