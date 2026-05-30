package com.example.project.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.*;

import com.example.project.dto.SignalRequestDTO;
import com.example.project.entity.*;
import com.example.project.enums.*;
import com.example.project.event.TropelSignalCreatedEvent;
import com.example.project.repository.*;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;

@ExtendWith(MockitoExtension.class)
class SignalServiceTest {

    @Mock
    private TropelRepository tropelRepository;

    @Mock
    private GuardianRepository guardianRepository;

    @Mock
    private SectorRepository sectorRepository;

    @Mock
    private TropelSignalRepository signalRepository;

    @Mock
    private CareResponseRepository careResponseRepository;

    @Mock
    private IaClassificationService iaService;

    @Mock
    private ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private SignalService signalService;

    private Tropel tropel;
    private Guardian guardian;
    private Sector sector;
    private SignalRequestDTO request;

    @BeforeEach
    void setUp() {
        sector = Sector.builder()
            .id(1L)
            .sectorCode("TEST")
            .capacity(10)
            .currentLoad(1)
            .stabilityLevel(100)
            .build();
        guardian = Guardian.builder()
            .id(1L)
            .displayName("Cam")
            .email("c@t.com")
            .notificationEmail("c@t.com")
            .build();
        tropel = Tropel.builder()
            .id(1L)
            .name("Bloby")
            .species(Species.BLOBITO)
            .guardian(guardian)
            .sector(sector)
            .energyLevel(80)
            .chaosIndex(10)
            .mutationStage(0)
            .vitalState(VitalState.ESTABLE)
            .build();

        request = new SignalRequestDTO();
        request.setTropelId(1L);
        request.setGuardianId(1L);
        request.setSenderTag("sensor");
        request.setRawContent("Señal de hambre extrema");
    }

    // Test 1: Clasificación exitosa -> estado RECIBIDA, persistencia, evento
    @Test
    void successfulClassification_shouldPersistAndPublishEvent() {
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenReturn(
            new IaClassificationService.ClassificationResult(
                SignalType.HAMBRE,
                Severity.LEVE,
                "Lab",
                "Dar comida",
                "Hambre canina"
            )
        );

        // Simular que el repositorio asigna un ID a la señal guardada
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L); // ¡importante! para que el evento no tenga source null
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);

        TropelSignal signal = signalService.processSignal(request);

        assertEquals(SignalType.HAMBRE, signal.getSignalType());
        assertEquals(Severity.LEVE, signal.getSeverity());
        assertEquals(SignalStatus.RECIBIDA, signal.getStatus());
        verify(eventPublisher).publishEvent(
            any(TropelSignalCreatedEvent.class)
        );
        assertEquals(75, tropel.getEnergyLevel());
        assertEquals(15, tropel.getChaosIndex());
    }

    // Test 2: IA devuelve texto extra → el parser extrae JSON limpio (simula éxito)
    @Test
    void iaWithExtraText_shouldStillParse() {
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenReturn(
            new IaClassificationService.ClassificationResult(
                SignalType.FUGA,
                Severity.GRAVE,
                "Equipo",
                "Bloquear",
                null
            )
        );
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L);
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);

        TropelSignal signal = signalService.processSignal(request);
        assertEquals(SignalType.FUGA, signal.getSignalType());
        verify(eventPublisher).publishEvent(any());
    }

    // Test 3: IA falla → fallback, estado ERROR, no publica evento
    @Test
    void iaFailure_shouldApplyFallback() {
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenThrow(
            new RuntimeException("Service unavailable")
        );
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L);
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);

        TropelSignal signal = signalService.processSignal(request);

        assertEquals(SignalType.SENAL_CORRUPTA, signal.getSignalType());
        assertEquals(Severity.LEVE, signal.getSeverity());
        assertEquals(SignalStatus.ERROR, signal.getStatus());
        verify(eventPublisher, never()).publishEvent(any());
    }

    // Test 4: Severidad CRITICO → stats extremos
    @Test
    void criticalSeverity_shouldUpdateStatsHeavily() {
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenReturn(
            new IaClassificationService.ClassificationResult(
                SignalType.MUTACION,
                Severity.CRITICO,
                "Div",
                "Aislar",
                null
            )
        );
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L);
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);

        TropelSignal signal = signalService.processSignal(request);

        assertEquals(50, tropel.getEnergyLevel()); // 80-30
        assertEquals(55, tropel.getChaosIndex()); // 10+45
        assertEquals(1, tropel.getMutationStage()); // 0+1
        assertEquals(VitalState.MUTANDO, tropel.getVitalState());
    }

    // Test 5: Publicación de evento solo en éxito
    @Test
    void eventPublication_successVsFailure() {
        // Éxito
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenReturn(
            new IaClassificationService.ClassificationResult(
                SignalType.HAMBRE,
                Severity.LEVE,
                "L",
                "A",
                null
            )
        );
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L);
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);
        signalService.processSignal(request);
        verify(eventPublisher, times(1)).publishEvent(any());

        // Fallo
        reset(
            eventPublisher,
            iaService,
            signalRepository,
            careResponseRepository
        );
        when(tropelRepository.findById(1L)).thenReturn(Optional.of(tropel));
        when(guardianRepository.findById(1L)).thenReturn(Optional.of(guardian));
        when(iaService.classify(anyString())).thenThrow(new RuntimeException());
        when(signalRepository.save(any(TropelSignal.class))).thenAnswer(inv -> {
            TropelSignal s = inv.getArgument(0);
            s.setId(10L);
            return s;
        });
        when(careResponseRepository.save(any())).thenReturn(null);
        signalService.processSignal(request);
        verify(eventPublisher, never()).publishEvent(any());
    }
}
