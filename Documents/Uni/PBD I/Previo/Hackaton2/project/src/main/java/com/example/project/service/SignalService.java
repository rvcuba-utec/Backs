package com.example.project.service;

import com.example.project.dto.SignalRequestDTO;
import com.example.project.entity.*;
import com.example.project.enums.*;
import com.example.project.event.TropelSignalCreatedEvent;
import com.example.project.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class SignalService {

    private final TropelRepository tropelRepository;
    private final GuardianRepository guardianRepository;
    private final SectorRepository sectorRepository;
    private final TropelSignalRepository signalRepository;
    private final CareResponseRepository careResponseRepository;
    private final IaClassificationService iaService;
    private final ApplicationEventPublisher eventPublisher; // nuevo

    @Transactional
    public TropelSignal processSignal(SignalRequestDTO request) {
        Tropel tropel = tropelRepository
            .findById(request.getTropelId())
            .orElseThrow(() ->
                new IllegalArgumentException("Tropel no encontrado")
            );
        Guardian guardian = guardianRepository
            .findById(request.getGuardianId())
            .orElseThrow(() ->
                new IllegalArgumentException("Guardian no encontrado")
            );

        if (!tropel.getGuardian().getId().equals(guardian.getId())) {
            throw new IllegalArgumentException(
                "El guardián no es el dueño del Tropel"
            );
        }

        TropelSignal signal = TropelSignal.builder()
            .tropel(tropel)
            .guardian(guardian)
            .senderTag(request.getSenderTag())
            .rawContent(request.getRawContent())
            .status(SignalStatus.RECIBIDA)
            .build();

        try {
            IaClassificationService.ClassificationResult result =
                iaService.classify(request.getRawContent());
            signal.setSignalType(result.signalType());
            signal.setSeverity(result.severity());
            signal.setAssignedUnit(result.assignedUnit());
            signal.setRecommendedAction(result.recommendedAction());
            signal.setPersonalityNote(result.personalityNote());

            // Actualizar stats del Tropel y Sector
            updateTropelStats(tropel, result.severity(), result.signalType());

            // Crear CareResponse obligatorio
            ResponseCode responseCode = mapToResponseCode(result.signalType());
            CareResponse care = CareResponse.builder()
                .signal(signal)
                .responseCode(responseCode)
                .description(result.recommendedAction())
                .build();

            signalRepository.save(signal);
            careResponseRepository.save(care);

            // Publicar evento SOLO cuando la IA fue exitosa
            eventPublisher.publishEvent(
                new TropelSignalCreatedEvent(signal.getId())
            );

            log.info(
                "Señal clasificada: {} | Tropel: {} | Severidad: {}",
                signal.getSignalType(),
                tropel.getName(),
                signal.getSeverity()
            );
        } catch (RuntimeException e) {
            log.error(
                "Fallback aplicado para la señal del Tropel {}",
                tropel.getName(),
                e
            );
            signal.setSignalType(SignalType.SENAL_CORRUPTA);
            signal.setSeverity(Severity.LEVE);
            signal.setAssignedUnit("Archivo de Senales");
            signal.setRecommendedAction(
                "Archivar la señal y revisar manualmente si se repite."
            );
            signal.setStatus(SignalStatus.ERROR);
            signal.setPersonalityNote(null);

            CareResponse care = CareResponse.builder()
                .signal(signal)
                .responseCode(ResponseCode.ARCHIVE_AND_IGNORE)
                .description(
                    "Archivar la señal y revisar manualmente si se repite."
                )
                .build();

            signalRepository.save(signal);
            careResponseRepository.save(care);
            // NO se publica evento cuando falla la IA
        }

        return signal;
    }

    private void updateTropelStats(
        Tropel tropel,
        Severity severity,
        SignalType signalType
    ) {
        int energyChange = 0,
            chaosChange = 0,
            mutationChange = 0;

        switch (severity) {
            case LEVE -> {
                energyChange = -5;
                chaosChange = 5;
            }
            case MODERADO -> {
                energyChange = -10;
                chaosChange = 15;
            }
            case GRAVE -> {
                energyChange = -20;
                chaosChange = 30;
            }
            case CRITICO -> {
                energyChange = -30;
                chaosChange = 45;
                mutationChange = 1;
            }
        }

        int newEnergy = Math.max(
            0,
            Math.min(100, tropel.getEnergyLevel() + energyChange)
        );
        int newChaos = Math.max(
            0,
            Math.min(100, tropel.getChaosIndex() + chaosChange)
        );
        int newMutation = Math.max(
            0,
            Math.min(5, tropel.getMutationStage() + mutationChange)
        );

        tropel.setEnergyLevel(newEnergy);
        tropel.setChaosIndex(newChaos);
        tropel.setMutationStage(newMutation);

        // Actualizar vitalState según reglas
        if (newChaos >= 80) {
            tropel.setVitalState(VitalState.CRITICO);
        } else if (newChaos < 80 && newEnergy <= 20) {
            tropel.setVitalState(VitalState.HAMBRIENTO);
        } else if (severity == Severity.CRITICO) {
            tropel.setVitalState(VitalState.MUTANDO);
        } else if (severity == Severity.GRAVE) {
            tropel.setVitalState(VitalState.AGITADO);
        } // si no, no cambia

        tropelRepository.save(tropel);

        // Afectación al sector
        Sector sector = tropel.getSector();
        if (signalType == SignalType.FUGA) {
            int newStability = Math.max(0, sector.getStabilityLevel() - 10);
            sector.setStabilityLevel(newStability);
        } else if (signalType == SignalType.REPRODUCCION_MASIVA) {
            int newStability = Math.max(0, sector.getStabilityLevel() - 15);
            sector.setStabilityLevel(newStability);
        }
        sectorRepository.save(sector);
    }

    private ResponseCode mapToResponseCode(SignalType signalType) {
        return switch (signalType) {
            case HAMBRE -> ResponseCode.DISPATCH_NUTRIENT_PACK;
            case ABANDONO -> ResponseCode.SEND_COMPANIONSHIP_PROTOCOL;
            case MUTACION -> ResponseCode.ISOLATE_AND_OBSERVE;
            case FUGA -> ResponseCode.ACTIVATE_SECTOR_LOCK;
            case CONFLICTO -> ResponseCode.DEPLOY_MEDIATION_FIELD;
            case REPRODUCCION_MASIVA -> ResponseCode.ENABLE_POPULATION_CONTROL;
            case SENAL_CORRUPTA -> ResponseCode.ARCHIVE_AND_IGNORE;
        };
    }
}
