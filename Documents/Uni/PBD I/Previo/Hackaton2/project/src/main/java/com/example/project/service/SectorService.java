package com.example.project.service;

import com.example.project.entity.Sector;
import com.example.project.repository.SectorRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class SectorService {

    private final SectorRepository repository;

    @Transactional(readOnly = true)
    public List<Sector> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Sector findById(Long id) {
        return repository
            .findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Sector no encontrado"
                )
            );
    }

    @Transactional
    public Sector create(Sector sector) {
        if (repository.existsBySectorCode(sector.getSectorCode())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Código de sector ya existe"
            );
        }
        // currentLoad y stabilityLevel ya tienen defaults en la entidad (0 y 100)
        return repository.save(sector);
    }
}
