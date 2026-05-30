package com.example.project.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.example.project.entity.*;
import com.example.project.enums.Species; // <-- AÑADIR ESTE IMPORT
import com.example.project.repository.*;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class TropelServiceTest {

    @Mock
    private TropelRepository tropelRepository;

    @Mock
    private SectorRepository sectorRepository;

    @Mock
    private GuardianRepository guardianRepository;

    @InjectMocks
    private TropelService tropelService;

    @Test
    void createTropel_whenSectorFull_shouldThrowBadRequest() {
        Sector fullSector = Sector.builder()
            .id(1L)
            .capacity(1)
            .currentLoad(1)
            .build();
        Tropel tropel = Tropel.builder()
            .name("Nuevo")
            .species(Species.BLOBITO)
            .build(); // Species importado
        tropel.setSector(Sector.builder().id(1L).build());
        tropel.setGuardian(Guardian.builder().id(1L).build());

        when(sectorRepository.findById(1L)).thenReturn(Optional.of(fullSector));
        when(guardianRepository.findById(1L)).thenReturn(
            Optional.of(new Guardian())
        );

        assertThrows(ResponseStatusException.class, () ->
            tropelService.create(tropel)
        );
    }
}
