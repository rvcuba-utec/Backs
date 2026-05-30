package com.example.project.dto;

import com.example.project.enums.RoleName;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserResponse {

    private Long id;

    private String username;

    private String email;

    private RoleName role;
}
