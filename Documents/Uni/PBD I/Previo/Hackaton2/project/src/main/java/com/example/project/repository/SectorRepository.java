package com.example.project.repository;

import com.example.project.entity.Sector;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectorRepository extends JpaRepository<Sector, Long> {
    Optional<Sector> findBySectorCode(String sectorCode);
    boolean existsBySectorCode(String sectorCode);
}
