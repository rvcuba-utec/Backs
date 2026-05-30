package com.example.project.controller;

import com.example.project.dto.SectorDTO;
import com.example.project.entity.Sector;
import com.example.project.service.SectorService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/sectors")
@RequiredArgsConstructor
public class SectorController {

    private final SectorService sectorService;

    @GetMapping
    public List<SectorDTO> getAll() {
        return sectorService
            .findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public SectorDTO getById(@PathVariable Long id) {
        Sector sector = sectorService.findById(id);
        return toDto(sector);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SectorDTO create(@RequestBody Sector sector) {
        Sector saved = sectorService.create(sector);
        return toDto(saved);
    }

    private SectorDTO toDto(Sector s) {
        SectorDTO dto = new SectorDTO();
        dto.setId(s.getId());
        dto.setSectorCode(s.getSectorCode());
        dto.setClimate(s.getClimate().name());
        dto.setCapacity(s.getCapacity());
        dto.setCurrentLoad(s.getCurrentLoad());
        dto.setStabilityLevel(s.getStabilityLevel());
        dto.setCreatedAt(s.getCreatedAt());
        return dto;
    }
}
