package com.example.project.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import com.example.project.model.Sale;
import com.example.project.repository.SaleRepository;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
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
    private SalesAggregationService service;

    private Sale createSale(
        String sku,
        int units,
        double price,
        String branch,
        LocalDate soldAt
    ) {
        Sale sale = new Sale();
        sale.setSku(sku);
        sale.setUnits(units);
        sale.setPrice(BigDecimal.valueOf(price));
        sale.setBranch(branch);
        sale.setSoldAt(soldAt.atStartOfDay());
        return sale;
    }

    @Test
    void shouldCalculateCorrectAggregatesWithValidData() {
        // Given
        LocalDate from = LocalDate.now().minusDays(7);
        LocalDate to = LocalDate.now();
        List<Sale> mockSales = List.of(
            createSale("OREO_CLASSIC", 10, 1.99, "Miraflores", from),
            createSale("OREO_DOUBLE", 5, 2.49, "San Isidro", from.plusDays(1)),
            createSale("OREO_CLASSIC", 15, 1.99, "Miraflores", from.plusDays(2))
        );
        when(
            saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(any(), any())
        ).thenReturn(mockSales);

        // When
        SalesAggregates result = service.calculateAggregates(from, to, null);

        // Then
        assertThat(result.getTotalUnits()).isEqualTo(30);
        assertThat(result.getTotalRevenue()).isEqualTo(
            BigDecimal.valueOf(42.43)
        );
        assertThat(result.getTopSku()).isEqualTo("OREO_CLASSIC");
        assertThat(result.getTopBranch()).isEqualTo("Miraflores");
    }

    @Test
    void shouldHandleEmptySalesList() {
        // Given
        LocalDate from = LocalDate.now().minusDays(7);
        LocalDate to = LocalDate.now();
        when(
            saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(any(), any())
        ).thenReturn(List.of());

        // When
        SalesAggregates result = service.calculateAggregates(from, to, null);

        // Then
        assertThat(result.getTotalUnits()).isZero();
        assertThat(result.getTotalRevenue()).isEqualByComparingTo(
            BigDecimal.ZERO
        );
        assertThat(result.getTopSku()).isEqualTo("N/A");
    }

    @Test
    void shouldFilterByBranchForBranchUsers() {
        // Given
        LocalDate from = LocalDate.now().minusDays(7);
        LocalDate to = LocalDate.now();
        List<Sale> allSales = List.of(
            createSale("OREO_A", 10, 1.00, "Miraflores", from),
            createSale("OREO_B", 20, 2.00, "San Isidro", from)
        );
        // Cuando se filtra por branch, el repo debe devolver solo esa branch
        when(
            saleRepository.findByBranchAndSoldAtBetween("Miraflores", from, to)
        ).thenReturn(List.of(allSales.get(0)));

        // When
        SalesAggregates result = service.calculateAggregates(
            from,
            to,
            "Miraflores"
        );

        // Then
        assertThat(result.getTotalUnits()).isEqualTo(10);
        assertThat(result.getTopBranch()).isEqualTo("Miraflores");
    }

    @Test
    void shouldFilterByDateRange() {
        // Given
        LocalDate from = LocalDate.of(2025, 9, 1);
        LocalDate to = LocalDate.of(2025, 9, 3);
        List<Sale> salesInDateRange = List.of(
            createSale("OREO_X", 5, 1.50, "Test", LocalDate.of(2025, 9, 2))
        );
        when(
            saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(from, to)
        ).thenReturn(salesInDateRange);

        // When
        SalesAggregates result = service.calculateAggregates(from, to, null);

        // Then
        assertThat(result.getTotalUnits()).isEqualTo(5);
        assertThat(result.getFrom()).isEqualTo(from);
        assertThat(result.getTo()).isEqualTo(to);
    }

    @Test
    void shouldIdentifyTopSkuWithTies() {
        // Given: Dos SKUs con mismas unidades - debe retornar uno (el primero en el stream)
        LocalDate from = LocalDate.now().minusDays(7);
        LocalDate to = LocalDate.now();
        List<Sale> mockSales = List.of(
            createSale("OREO_TIE_A", 10, 1.00, "Branch1", from),
            createSale("OREO_TIE_B", 10, 1.00, "Branch1", from)
        );
        when(
            saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(any(), any())
        ).thenReturn(mockSales);

        // When
        SalesAggregates result = service.calculateAggregates(from, to, null);

        // Then: Debe retornar uno de los dos (el comportamiento exacto depende del orden del stream)
        assertThat(result.getTotalUnits()).isEqualTo(20);
        assertThat(result.getTopSku()).isIn("OREO_TIE_A", "OREO_TIE_B");
    }
}
