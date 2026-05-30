package com.example.project.controller;

import com.example.project.dto.CareResponseDTO;
import com.example.project.dto.SignalRequestDTO;
import com.example.project.dto.TropelSignalDTO;
import com.example.project.entity.CareResponse;
import com.example.project.entity.TropelSignal;
import com.example.project.enums.Severity;
import com.example.project.enums.SignalType;
import com.example.project.repository.CareResponseRepository;
import com.example.project.repository.TropelSignalRepository;
import com.example.project.service.SignalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SignalController {

    private final SignalService signalService;
    private final CareResponseRepository careResponseRepository;
    private final TropelSignalRepository signalRepository;

    @PostMapping("/signals")
    public ResponseEntity<TropelSignalDTO> receiveSignal(
        @Valid @RequestBody SignalRequestDTO request
    ) {
        TropelSignal signal = signalService.processSignal(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(signal));
    }

    @GetMapping("/signals/{id}/care-response")
    public ResponseEntity<CareResponseDTO> getCareResponse(
        @PathVariable Long id
    ) {
        CareResponse care = careResponseRepository
            .findBySignalId(id)
            .orElseThrow(() ->
                new RuntimeException("CareResponse no encontrado")
            );
        CareResponseDTO dto = CareResponseDTO.builder()
            .id(care.getId())
            .signalId(care.getSignal().getId())
            .responseCode(care.getResponseCode().name())
            .description(care.getDescription())
            .createdAt(care.getCreatedAt())
            .build();
        return ResponseEntity.ok(dto);
    }

    // Endpoint paginado con filtro exacto: signalType + severity
    @GetMapping("/signals")
    public ResponseEntity<Page<TropelSignalDTO>> getSignals(
        @RequestParam(required = false) String signalType,
        @RequestParam(required = false) String severity,
        Pageable pageable
    ) {
        Page<TropelSignal> page;

        if (
            signalType != null &&
            !signalType.isBlank() &&
            severity != null &&
            !severity.isBlank()
        ) {
            SignalType typeEnum = SignalType.valueOf(signalType.toUpperCase());
            Severity sevEnum = Severity.valueOf(severity.toUpperCase());
            page = signalRepository.findBySignalTypeAndSeverity(
                typeEnum,
                sevEnum,
                pageable
            );
        } else {
            // Si no vienen ambos filtros, devolvemos todas las señales
            page = signalRepository.findAll(pageable);
        }

        return ResponseEntity.ok(page.map(this::toDto));
    }

    private TropelSignalDTO toDto(TropelSignal s) {
        TropelSignalDTO dto = new TropelSignalDTO();
        dto.setId(s.getId());
        dto.setTropelId(s.getTropel().getId());
        dto.setTropelName(s.getTropel().getName());
        dto.setGuardianId(s.getGuardian().getId());
        dto.setSenderTag(s.getSenderTag());
        dto.setRawContent(s.getRawContent());
        dto.setSignalType(
            s.getSignalType() != null ? s.getSignalType().name() : null
        );
        dto.setSeverity(
            s.getSeverity() != null ? s.getSeverity().name() : null
        );
        dto.setAssignedUnit(s.getAssignedUnit());
        dto.setRecommendedAction(s.getRecommendedAction());
        dto.setStatus(s.getStatus().name());
        dto.setPersonalityNote(s.getPersonalityNote());
        dto.setCreatedAt(s.getCreatedAt());
        dto.setUpdatedAt(s.getUpdatedAt());
        return dto;
    }
}
