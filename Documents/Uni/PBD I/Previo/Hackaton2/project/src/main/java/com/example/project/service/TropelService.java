package com.example.project.service;

import com.example.project.entity.Guardian;
import com.example.project.entity.Sector;
import com.example.project.entity.Tropel;
import com.example.project.enums.VitalState;
import com.example.project.repository.GuardianRepository;
import com.example.project.repository.SectorRepository;
import com.example.project.repository.TropelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class TropelService {

    private final TropelRepository tropelRepository;
    private final SectorRepository sectorRepository;
    private final GuardianRepository guardianRepository;

    @Transactional(readOnly = true)
    public Page<Tropel> findAll(Pageable pageable, VitalState vitalState) {
        if (vitalState != null) {
            return tropelRepository.findByVitalState(vitalState, pageable);
        }
        return tropelRepository.findAll(pageable);
    }

    @Transactional
    public Tropel create(Tropel tropel) {
        if (tropelRepository.existsByName(tropel.getName())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Nombre de Tropel ya existe"
            );
        }

        Sector sector = sectorRepository
            .findById(tropel.getSector().getId())
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Sector no existe"
                )
            );
        Guardian guardian = guardianRepository
            .findById(tropel.getGuardian().getId())
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Guardián no existe"
                )
            );

        if (sector.getCurrentLoad() >= sector.getCapacity()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El sector ha alcanzado su capacidad máxima"
            );
        }

        // incrementar carga del sector
        sector.setCurrentLoad(sector.getCurrentLoad() + 1);
        sectorRepository.save(sector);

        tropel.setSector(sector);
        tropel.setGuardian(guardian);
        // los valores por defecto (vitalState, energy, chaos, mutation) están en la entidad
        return tropelRepository.save(tropel);
    }
}
