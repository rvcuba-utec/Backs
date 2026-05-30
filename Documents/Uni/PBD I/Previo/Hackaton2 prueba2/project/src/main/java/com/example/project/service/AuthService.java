package com.example.project.service;

import com.example.project.dto.AuthResponse;
import com.example.project.dto.RegisterRequest;
import com.example.project.enums.Role;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import com.example.project.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public User register(RegisterRequest request) {
        // Validaciones de negocio
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El username ya está registrado");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        if (
            request.getRole() == Role.BRANCH &&
            (request.getBranch() == null || request.getBranch().isBlank())
        ) {
            throw new RuntimeException(
                "El campo 'branch' es obligatorio para usuarios BRANCH"
            );
        }
        if (request.getRole() == Role.CENTRAL && request.getBranch() != null) {
            throw new RuntimeException(
                "Usuarios CENTRAL no deben tener branch asignado"
            );
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setBranch(
            request.getRole() == Role.BRANCH ? request.getBranch() : null
        );

        return userRepository.save(user);
    }

    public AuthResponse login(String username, String password) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        String token = jwtUtil.generateToken(username);
        return new AuthResponse(token, 3600L, user.getRole(), user.getBranch());
    }
}
