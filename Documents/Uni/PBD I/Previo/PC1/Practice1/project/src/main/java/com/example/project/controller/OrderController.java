// FILE: src/main/java/com/example/project/controller/OrderController.java
package com.example.project.controller;

import com.example.project.dto.OrderRequest;
import com.example.project.dto.OrderResponse;
import com.example.project.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    /**
     * Endpoint protegido para crear una orden
     * URL: POST http://localhost:8080/api/orders
     * Requiere: Token JWT en la cabecera (Authorization: Bearer <token>)
     */
    @PostMapping
    @PreAuthorize("hasAuthority('ROLE_USER') or hasAuthority('ROLE_ADMIN')") // Validación por rol de tu diapo
    public ResponseEntity<OrderResponse> createOrder(
        @Valid @RequestBody OrderRequest request
    ) {
        OrderResponse response = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
