package com.example.project.repository;

import com.example.project.entity.CareResponse;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CareResponseRepository
    extends JpaRepository<CareResponse, Long>
{
    Optional<CareResponse> findBySignalId(Long signalId);
}
