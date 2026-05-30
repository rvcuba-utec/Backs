package com.example.project.repository;

import com.example.project.model.Sale;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleRepository extends JpaRepository<Sale, String> {
    // Para listados paginados con filtros combinados
    Page<Sale> findByBranchAndSoldAtBetween(
        String branch,
        LocalDateTime start,
        LocalDateTime end,
        Pageable pageable
    );
    Page<Sale> findBySoldAtBetween(
        LocalDateTime start,
        LocalDateTime end,
        Pageable pageable
    );
    Page<Sale> findByBranch(String branch, Pageable pageable);

    // Para el servicio de agregación (sin paginación)
    List<Sale> findByBranchAndSoldAtBetween(
        String branch,
        LocalDateTime start,
        LocalDateTime end
    );
    List<Sale> findBySoldAtBetween(LocalDateTime start, LocalDateTime end);
    List<Sale> findByBranch(String branch);
}
