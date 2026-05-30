package com.example.project.service;

import com.example.project.dto.SignInRequest;
import com.example.project.dto.TokenResponse;
import com.example.project.dto.UserResponse;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import com.example.project.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final ModelMapper modelMapper;

    public TokenResponse signIn(SignInRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );

        User user = userRepository
            .findByUsername(request.getUsername())
            .orElseThrow();
        String token = jwtService.generateToken(user);
        return new TokenResponse(token);
    }

    public UserResponse createUser(User userRequest) {
        userRequest.setPassword(
            passwordEncoder.encode(userRequest.getPassword())
        );
        User savedUser = userRepository.save(userRequest);
        return modelMapper.map(savedUser, UserResponse.class);
    }
}
