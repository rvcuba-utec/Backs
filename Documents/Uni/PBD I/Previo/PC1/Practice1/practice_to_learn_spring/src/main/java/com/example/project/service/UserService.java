package com.example.project.service;

import com.example.project.dto.UserRequest;
import com.example.project.dto.UserResponse;
import com.example.project.exception.BadRequestException;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.model.User;
import com.example.project.repository.UserRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserResponse create(UserRequest userRequest) {
        if (userRepository.findByEmail(userRequest.getEmail()).isPresent()) {
            throw new BadRequestException("Email already exists");
        }

        User user = modelMapper.map(userRequest, User.class);
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserResponse.class);
    }

    public UserResponse getById(Long id) {
        User user = userRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return modelMapper.map(user, UserResponse.class);
    }

    public List<UserResponse> getAll() {
        return userRepository
            .findAll()
            .stream()
            .map(user -> modelMapper.map(user, UserResponse.class))
            .toList();
    }

    public void deleteById(Long id) {
        if ((userRepository.findById(id)).isEmpty()) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }

    public UserResponse updateById(Long id, UserRequest userRequest) {
        User user = userRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (userRepository.findByEmail(userRequest.getEmail()).isEmpty()) {
            throw new BadRequestException("Email already exists");
        }

        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setRole(userRequest.getRole());

        userRepository.save(user);

        return modelMapper.map(user, UserResponse.class);
    }
}
