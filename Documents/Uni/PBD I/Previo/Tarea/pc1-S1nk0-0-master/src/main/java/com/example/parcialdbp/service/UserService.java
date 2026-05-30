package com.example.parcialdbp.service;

import com.example.parcialdbp.entity.User;
import com.example.parcialdbp.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;

    private User postUser(){

    }
}
