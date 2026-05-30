package com.example.project.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.example.project.model.Sale;
import com.example.project.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class SalesAggregationServiceTest {

    @Mock
    private SaleRepository saleRepository;

    @InjectMocks
    private SalesAggregationService aggregationService;

    private Sale createSale(
        String sku,
        int units,
        double price,
        String branch
    ) {
        Sale s = new Sale();
        s.setSku(sku);
        s.setUnits(units);
        s.setPrice(BigDecimal.valueOf(price));
        s.setBranch(branch);
        s.setSoldAt(LocalDateTime.now());
        return s;
    }

    @Test
    void shouldCalculateCorrectAggregatesWithValidData() {
        List<Sale> sales = List.of(
            createSale("OREO_CLASSIC", 10, 1.99, "Miraflores"),
            createSale("OREO_DOUBLE", 5, 2.49, "San Isidro"),
            createSale("OREO_CLASSIC", 15, 1.99, "Miraflores")
        );
        when(saleRepository.findBySoldAtBetween(any(), any())).thenReturn(
            sales
        );

        Map<String, Object> result = aggregationService.calculateAggregates(
            LocalDateTime.now().minusDays(7),
            LocalDateTime.now(),
            null
        );

        assertThat(result.get("totalUnits")).isEqualTo(25);
        assertThat(
            (BigDecimal) result.get("totalRevenue")
        ).isEqualByComparingTo("43.35");
        assertThat(result.get("topSku")).isEqualTo("OREO_CLASSIC");
        assertThat(result.get("topBranch")).isEqualTo("Miraflores");
    }

    @Test
    void shouldReturnZeroWhenNoSales() {
        when(saleRepository.findBySoldAtBetween(any(), any())).thenReturn(
            List.of()
        );

        Map<String, Object> result = aggregationService.calculateAggregates(
            LocalDateTime.now(),
            LocalDateTime.now(),
            null
        );

        assertThat(result.get("totalUnits")).isEqualTo(0);
        assertThat(
            (BigDecimal) result.get("totalRevenue")
        ).isEqualByComparingTo("0");
        assertThat(result.get("topSku")).isEqualTo("N/A");
        assertThat(result.get("topBranch")).isEqualTo("N/A");
    }

    @Test
    void shouldFilterByBranch() {
        List<Sale> sales = List.of(
            createSale("OREO_THINS", 20, 2.19, "San Isidro")
        );
        when(
            saleRepository.findByBranchAndSoldAtBetween(
                "San Isidro",
                any(),
                any()
            )
        ).thenReturn(sales);

        Map<String, Object> result = aggregationService.calculateAggregates(
            LocalDateTime.now().minusDays(7),
            LocalDateTime.now(),
            "San Isidro"
        );

        assertThat(result.get("totalUnits")).isEqualTo(20);
        assertThat(result.get("topBranch")).isEqualTo("San Isidro");
    }

    @Test
    void shouldFilterByDateRange() {
        LocalDateTime from = LocalDateTime.now().minusDays(7);
        LocalDateTime to = LocalDateTime.now();
        List<Sale> sales = List.of(createSale("X", 1, 1, "A"));
        when(saleRepository.findBySoldAtBetween(from, to)).thenReturn(sales);
        when(saleRepository.findBySoldAtBetween(any(), any())).thenReturn(
            List.of()
        );

        Map<String, Object> result = aggregationService.calculateAggregates(
            from,
            to,
            null
        );
        assertThat(result.get("totalUnits")).isEqualTo(1);
    }

    @Test
    void shouldPickTopSkuInCaseOfTie() {
        List<Sale> sales = List.of(
            createSale("A", 10, 1, "X"),
            createSale("B", 10, 1, "X")
        );
        when(saleRepository.findBySoldAtBetween(any(), any())).thenReturn(
            sales
        );

        Map<String, Object> result = aggregationService.calculateAggregates(
            LocalDateTime.now(),
            LocalDateTime.now(),
            null
        );
        // El código de agregación usa max sobre Comparator por valor,
        // si hay empate, cualquier opción es válida; podemos verificar que no sea null
        String topSku = (String) result.get("topSku");
        assertThat(topSku).isIn("A", "B");
    }
}
