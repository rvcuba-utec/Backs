package com.example.project.dto;

import com.example.project.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "El username no puede estar vacio")
    private String username;

    @NotBlank(message = "El password no puede estar vacio")
    @Size(min = 6, message = "El password debe tener mas de 6 caracteres")
    private String password;

    @Email
    private String email;

    @NotNull(message = "El rol es obligatorio (CENTRAL o BRANCH)")
    private Role role;

    @NotBlank(message = "Debes especificar la sucursal (branch)")
    private String branch;
}
