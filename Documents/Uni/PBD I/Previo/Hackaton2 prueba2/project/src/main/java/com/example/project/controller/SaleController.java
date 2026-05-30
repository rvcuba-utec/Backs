package com.example.project.controller;

import com.example.project.dto.SummaryRequest;
import com.example.project.dto.SummaryRequestResponse;
import com.example.project.event.ReportRequestedEvent;
import com.example.project.model.Sale;
import com.example.project.model.User;
import com.example.project.service.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
public class SaleController {

    @Autowired
    private SaleService saleService;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @PostMapping
    @PreAuthorize("hasAnyRole('CENTRAL', 'BRANCH')")
    public ResponseEntity<Sale> create(
        @RequestBody Sale sale,
        @AuthenticationPrincipal User currentUser
    ) {
        // BRANCH solo puede crear para su sucursal
        if (
            currentUser.getRole().name().equals("BRANCH") &&
            !sale.getBranch().equals(currentUser.getBranch())
        ) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        sale.setCreatedBy(currentUser);
        return ResponseEntity.status(201).body(saleService.createSale(sale));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('CENTRAL', 'BRANCH')")
    public ResponseEntity<List<Sale>> getAll(
        @RequestParam(required = false) LocalDate from,
        @RequestParam(required = false) LocalDate to,
        @AuthenticationPrincipal User currentUser
    ) {
        from = from != null ? from : LocalDate.now().minusDays(7);
        to = to != null ? to : LocalDate.now();

        List<Sale> sales = saleService.getSalesForUser(currentUser, from, to);
        return ResponseEntity.ok(sales);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('CENTRAL', 'BRANCH')")
    public ResponseEntity<Sale> getById(
        @PathVariable String id,
        @AuthenticationPrincipal User currentUser
    ) {
        Sale sale = saleService.getSaleById(id);
        // Validar permisos por branch
        if (
            currentUser.getRole().name().equals("BRANCH") &&
            !sale.getBranch().equals(currentUser.getBranch())
        ) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return ResponseEntity.ok(sale);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('CENTRAL')") // Solo CENTRAL puede eliminar
    public ResponseEntity<Void> delete(@PathVariable String id) {
        saleService.deleteSale(id);
        return ResponseEntity.noContent().build();
    }

    // === ENDPOINT ASÍNCRONO DE RESUMEN ===
    @PostMapping("/summary/weekly")
    @PreAuthorize("hasAnyRole('CENTRAL', 'BRANCH')")
    public ResponseEntity<SummaryRequestResponse> requestWeeklySummary(
        @RequestBody SummaryRequest request,
        @AuthenticationPrincipal User currentUser
    ) {
        // Validar branch para usuarios BRANCH
        String branch = currentUser.getRole().name().equals("BRANCH")
            ? currentUser.getBranch()
            : request.getBranch();

        if (
            currentUser.getRole().name().equals("BRANCH") &&
            request.getBranch() != null &&
            !request.getBranch().equals(currentUser.getBranch())
        ) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        LocalDate from =
            request.getFrom() != null
                ? request.getFrom()
                : LocalDate.now().minusDays(7);
        LocalDate to =
            request.getTo() != null ? request.getTo() : LocalDate.now();
        String requestId =
            "req_" + UUID.randomUUID().toString().substring(0, 8);

        // Publicar evento para procesamiento asíncrono
        eventPublisher.publishEvent(
            new ReportRequestedEvent(
                this,
                requestId,
                from,
                to,
                branch,
                request.getEmailTo(),
                false
            )
        );

        return ResponseEntity.status(202).body(
            new SummaryRequestResponse(
                requestId,
                "PROCESSING",
                "Su solicitud está siendo procesada. Recibirá el resumen en " +
                    request.getEmailTo(),
                "30-60 segundos"
            )
        );
    }

    // Endpoint bonus para versión premium
    @PostMapping("/summary/weekly/premium")
    @PreAuthorize("hasAnyRole('CENTRAL', 'BRANCH')")
    public ResponseEntity<SummaryRequestResponse> requestPremiumSummary(
        @RequestBody SummaryRequest request,
        @AuthenticationPrincipal User currentUser
    ) {
        // Misma lógica que arriba, pero con premium=true
        String branch = currentUser.getRole().name().equals("BRANCH")
            ? currentUser.getBranch()
            : request.getBranch();

        LocalDate from =
            request.getFrom() != null
                ? request.getFrom()
                : LocalDate.now().minusDays(7);
        LocalDate to =
            request.getTo() != null ? request.getTo() : LocalDate.now();
        String requestId =
            "req_premium_" + UUID.randomUUID().toString().substring(0, 8);

        eventPublisher.publishEvent(
            new ReportRequestedEvent(
                this,
                requestId,
                from,
                to,
                branch,
                request.getEmailTo(),
                true
            )
        );

        return ResponseEntity.status(202).body(
            new SummaryRequestResponse(
                requestId,
                "PROCESSING",
                "Reporte premium con gráficos y PDF en camino a " +
                    request.getEmailTo(),
                "60-90 segundos",
                List.of("HTML_FORMAT", "CHARTS", "PDF_ATTACHMENT")
            )
        );
    }
}
