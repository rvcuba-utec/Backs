package com.example.project.dto;

import com.example.project.role.RoleName;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserResponse {

    private Long id;

    private String name;

    private String email;

    private RoleName role;
}
