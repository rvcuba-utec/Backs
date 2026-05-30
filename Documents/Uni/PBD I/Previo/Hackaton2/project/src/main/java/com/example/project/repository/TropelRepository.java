package com.example.project.repository;

import com.example.project.entity.Tropel;
import com.example.project.enums.VitalState;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TropelRepository extends JpaRepository<Tropel, Long> {
    boolean existsByName(String name);
    long countBySectorId(Long sectorId);
    // --- estos dos métodos nuevos ---
    Page<Tropel> findAll(Pageable pageable);
    Page<Tropel> findByVitalState(VitalState vitalState, Pageable pageable);
}
