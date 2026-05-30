package com.example.project.service;

import com.example.project.dto.AuthResponse;
import com.example.project.dto.RegisterRequest;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import com.example.project.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public User register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El usuario ya existe"
            );
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El email ya está registrado"
            );
        }
        // Validar branch obligatorio para BRANCH
        if (
            request.getRole().name().equals("BRANCH") &&
            (request.getBranch() == null || request.getBranch().isBlank())
        ) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El campo 'branch' es obligatorio para el rol BRANCH"
            );
        }
        if (request.getRole().name().equals("CENTRAL")) {
            request.setBranch(null); // asegurar nulo
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        user.setBranch(request.getBranch());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);
    }

    public AuthResponse login(String username, String password) {
        User user = userRepository
            .findByUsername(username)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Usuario no encontrado"
                )
            );

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Contraseña incorrecta"
            );
        }

        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(
            token,
            jwtUtil.getExpirationInSeconds(),
            user.getRole().name(),
            user.getBranch()
        );
    }
}
