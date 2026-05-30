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
        return "Este mensaje es público";
    }

    @GetMapping("/protegido")
    public String protegido() {
        return "Si ves esto, tu TOKEN funciona correctamente.";
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('CENTRAL')")
    public String soloCentral() {
        return "Bienvenido, Central.";
    }

    @GetMapping("/branch")
    @PreAuthorize("hasRole('BRANCH')")
    public String soloBranch() {
        return "Bienvenido, usuario de sucursal.";
    }
}
