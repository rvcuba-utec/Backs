package com.example.project.service;

import com.example.project.dto.UserResponse;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserResponse getById(Long id) {
        User user = userRepository
            .findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Usuario no encontrado")
            );
        return modelMapper.map(user, UserResponse.class);
    }
}
