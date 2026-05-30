// FILE: src/main/java/com/example/project/controller/AuthController.java
package com.example.project.controller;

import com.example.project.dto.SignInRequest;
import com.example.project.dto.TokenResponse;
import com.example.project.dto.UserResponse;
import com.example.project.model.User;
import com.example.project.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Endpoint para iniciar sesión (Login)
     * URL: POST http://localhost:8080/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<TokenResponse> login(
        @Valid @RequestBody SignInRequest request
    ) {
        TokenResponse response = authService.signIn(request);
        return ResponseEntity.ok(response);
    }

    /**
     * Endpoint para registrar un nuevo usuario
     * URL: POST http://localhost:8080/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
        @Valid @RequestBody User userRequest
    ) {
        UserResponse response = authService.createUser(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
