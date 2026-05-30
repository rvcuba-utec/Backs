package com.example.project.repository;

import com.example.project.model.Sale;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, String> {
    // Para filtrado por branch y fechas (BRANCH users)
    List<Sale> findByBranchAndSoldAtBetween(
        String branch,
        LocalDate from,
        LocalDate to
    );

    // Para filtrado global por fechas (CENTRAL users)
    List<Sale> findBySoldAtBetweenOrderBySoldAtDesc(
        LocalDate from,
        LocalDate to
    );

    // Para filtrado combinado
    List<Sale> findByBranchAndSoldAtBetweenOrderBySoldAtDesc(
        String branch,
        LocalDate from,
        LocalDate to
    );
}
