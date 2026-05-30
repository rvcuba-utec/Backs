package com.example.project.dto;

import com.example.project.enums.Role;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "El username no puede estar vacío")
    @Pattern(regexp = "^[a-zA-Z0-9._]{3,30}$", message = "Username inválido")
    private String username;

    @NotBlank(message = "El password no puede estar vacío")
    @Size(min = 8, message = "El password debe tener al menos 8 caracteres")
    private String password;

    @Email(message = "Formato de email inválido")
    private String email;

    @NotNull(message = "El rol es obligatorio (CENTRAL o BRANCH)")
    private Role role;

    private String branch; // null para CENTRAL, obligatorio para BRANCH (validar en servicio)
}
