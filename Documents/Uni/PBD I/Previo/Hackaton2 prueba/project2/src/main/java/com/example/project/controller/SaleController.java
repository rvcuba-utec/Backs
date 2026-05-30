package com.example.project.controller;

import com.example.project.dto.SummaryRequest;
import com.example.project.dto.SummaryResponse;
import com.example.project.model.Sale;
import com.example.project.model.User;
import com.example.project.service.SaleService;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @PostMapping
    public ResponseEntity<?> create(
        @RequestBody Sale sale,
        Authentication auth
    ) {
        try {
            User currentUser = (User) auth.getPrincipal();
            Sale created = saleService.createSale(sale, currentUser);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (ResponseStatusException ex) {
            return ResponseEntity.status(ex.getStatusCode()).body(
                ex.getReason()
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
        @PathVariable String id,
        Authentication auth
    ) {
        User currentUser = (User) auth.getPrincipal();
        Sale sale = saleService.getSaleById(id, currentUser);
        return ResponseEntity.ok(sale);
    }

    @GetMapping
    public ResponseEntity<Page<Sale>> getAll(
        @RequestParam(required = false) @DateTimeFormat(
            iso = DateTimeFormat.ISO.DATE
        ) LocalDate from,
        @RequestParam(required = false) @DateTimeFormat(
            iso = DateTimeFormat.ISO.DATE
        ) LocalDate to,
        @RequestParam(required = false) String branch,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size,
        Authentication auth
    ) {
        User currentUser = (User) auth.getPrincipal();
        // Convertir LocalDate a LocalDateTime para el repositorio
        LocalDateTime start = (from != null) ? from.atStartOfDay() : null;
        LocalDateTime end = (to != null) ? to.atTime(LocalTime.MAX) : null;
        Page<Sale> sales = saleService.getAllSales(
            start,
            end,
            branch,
            page,
            size,
            currentUser
        );
        return ResponseEntity.ok(sales);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
        @PathVariable String id,
        @RequestBody Sale sale,
        Authentication auth
    ) {
        User currentUser = (User) auth.getPrincipal();
        Sale updated = saleService.updateSale(id, sale, currentUser);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('CENTRAL')")
    public ResponseEntity<?> delete(@PathVariable String id) {
        saleService.deleteSale(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/summary/weekly")
    public ResponseEntity<?> requestSummary(
        @RequestBody SummaryRequest request,
        Authentication auth
    ) {
        User currentUser = (User) auth.getPrincipal();
        // Si la fecha no se proporciona, usar la última semana
        if (request.getFrom() == null || request.getTo() == null) {
            request.setTo(LocalDate.now());
            request.setFrom(LocalDate.now().minusWeeks(1));
        }
        SummaryResponse response = saleService.requestWeeklySummary(
            request,
            currentUser
        );
        return ResponseEntity.accepted().body(response);
    }
}
