package com.example.project.dto;

import com.example.project.enums.RoleType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {

    private String name;

    @Email
    private String email;

    @Size(min = 8, max = 16)
    private String password;

    private RoleType role;
}
