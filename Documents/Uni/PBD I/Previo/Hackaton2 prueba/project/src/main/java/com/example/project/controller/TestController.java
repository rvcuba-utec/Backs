package com.example.project.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/publico")
    public String publico() {
        return "Este mensaje es público (si configuraste permitAll)";
    }

    @GetMapping("/protegido")
    public String protegido() {
        return "Si ves esto, tu TOKEN funciona correctamente.";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')") // Busca ROLE_ADMIN
    public String soloAdmin() {
        return "Bienvenido, Administrador.";
    }

    @GetMapping("/branch")
    @PreAuthorize("hasRole('BRANCH_USER')") // Busca ROLE_BRANCH_USER
    public String soloBranch() {
        return "Bienvenido, usuario de Sucursal.";
    }
}
