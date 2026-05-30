package com.example.parcialdbp.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDto {
    @NotBlank

    private String username;

    @NotBlank
    @Email
    @Pattern(regexp = "^+@utec.edu.pe$", message = "Email tiene que tener @utec.edu.pe")
    private String email;

    @NotBlank
    @Size(min = 9, message = "La contrasenia tiene qu tener mas de 8 chars")
    private String password;

}
