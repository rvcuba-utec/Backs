package com.example.project.dto;

import com.example.project.role.RoleName;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class UserRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @Email(message = "Email debe tener formato válido")
    private String email;

    @NotBlank
    @Size(min = 6, message = "El password debe tener al menos 6 caracteres")
    private String password;

    private RoleName role;
}
