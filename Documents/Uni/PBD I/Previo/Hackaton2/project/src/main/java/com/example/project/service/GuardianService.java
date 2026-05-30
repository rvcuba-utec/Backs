package com.example.project.service;

import com.example.project.entity.Guardian;
import com.example.project.repository.GuardianRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class GuardianService {

    private final GuardianRepository repository;

    @Transactional(readOnly = true)
    public List<Guardian> findAll() {
        return repository.findAll();
    }

    @Transactional
    public Guardian create(Guardian guardian) {
        if (repository.existsByEmail(guardian.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email ya registrado"
            );
        }
        return repository.save(guardian);
    }
}
