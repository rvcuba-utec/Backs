package com.example.project.dto;

import com.example.project.enums.RoleType;
import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private RoleType role;
}
