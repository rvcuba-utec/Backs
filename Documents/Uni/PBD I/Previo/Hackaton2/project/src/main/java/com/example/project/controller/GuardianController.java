package com.example.project.controller;

import com.example.project.dto.GuardianDTO;
import com.example.project.entity.Guardian;
import com.example.project.service.GuardianService;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/guardians")
@RequiredArgsConstructor
public class GuardianController {

    private final GuardianService guardianService;

    @GetMapping
    public List<GuardianDTO> getAll() {
        return guardianService
            .findAll()
            .stream()
            .map(this::toDto)
            .collect(Collectors.toList());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GuardianDTO create(@RequestBody Guardian guardian) {
        try {
            Guardian saved = guardianService.create(guardian);
            return toDto(saved);
        } catch (ResponseStatusException e) {
            throw e; // re-throw, Spring lo maneja
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                e.getMessage()
            );
        }
    }

    private GuardianDTO toDto(Guardian g) {
        GuardianDTO dto = new GuardianDTO();
        dto.setId(g.getId());
        dto.setDisplayName(g.getDisplayName());
        dto.setEmail(g.getEmail());
        dto.setNotificationEmail(g.getNotificationEmail());
        dto.setCreatedAt(g.getCreatedAt());
        return dto;
    }
}
