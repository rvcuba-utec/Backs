package com.example.project.controller;

import com.example.project.dto.TropelDTO;
import com.example.project.entity.Tropel;
import com.example.project.enums.VitalState;
import com.example.project.service.TropelService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tropels")
@RequiredArgsConstructor
public class TropelController {

    private final TropelService tropelService;

    @GetMapping
    public Page<TropelDTO> getAll(
        @RequestParam(required = false) String vitalState,
        Pageable pageable
    ) {
        VitalState stateEnum = null;
        if (vitalState != null && !vitalState.isBlank()) {
            stateEnum = VitalState.valueOf(vitalState.toUpperCase());
        }
        return tropelService.findAll(pageable, stateEnum).map(this::toDto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TropelDTO create(@RequestBody Tropel tropel) {
        Tropel saved = tropelService.create(tropel);
        return toDto(saved);
    }

    private TropelDTO toDto(Tropel t) {
        TropelDTO dto = new TropelDTO();
        dto.setId(t.getId());
        dto.setName(t.getName());
        dto.setSpecies(t.getSpecies().name());
        dto.setVitalState(t.getVitalState().name());
        dto.setEnergyLevel(t.getEnergyLevel());
        dto.setChaosIndex(t.getChaosIndex());
        dto.setMutationStage(t.getMutationStage());
        dto.setSectorId(t.getSector().getId());
        dto.setGuardianId(t.getGuardian().getId());
        dto.setCreatedAt(t.getCreatedAt());
        dto.setUpdatedAt(t.getUpdatedAt());
        return dto;
    }
}
