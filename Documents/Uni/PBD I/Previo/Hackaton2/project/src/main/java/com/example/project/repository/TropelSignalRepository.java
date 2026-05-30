package com.example.project.repository;

import com.example.project.entity.TropelSignal;
import com.example.project.enums.Severity;
import com.example.project.enums.SignalType;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TropelSignalRepository
    extends JpaRepository<TropelSignal, Long>
{
    @Query(
        "SELECT s FROM TropelSignal s WHERE s.tropel.id = :tropelId AND s.personalityNote IS NOT NULL ORDER BY s.createdAt DESC"
    )
    List<TropelSignal> findDiaryEntriesByTropelId(Long tropelId);

    // Nuevo método para filtro por tipo y gravedad con paginación
    Page<TropelSignal> findBySignalTypeAndSeverity(
        SignalType signalType,
        Severity severity,
        Pageable pageable
    );
}
