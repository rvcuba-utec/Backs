package com.example.project.service;

import com.example.project.dto.SummaryRequest;
import com.example.project.dto.SummaryResponse;
import com.example.project.events.ReportRequestedEvent;
import com.example.project.model.Sale;
import com.example.project.model.User;
import com.example.project.repository.SaleRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class SaleService {

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private ApplicationEventPublisher eventPublisher;

    public Sale createSale(Sale sale, User currentUser) {
        // Usuario BRANCH solo puede crear para su sucursal
        if (currentUser.getRole().name().equals("BRANCH")) {
            if (!currentUser.getBranch().equals(sale.getBranch())) {
                throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No puedes crear ventas para otra sucursal"
                );
            }
        }
        sale.setCreatedBy(currentUser.getUsername());
        return saleRepository.save(sale);
    }

    public Sale getSaleById(String id, User currentUser) {
        Sale sale = saleRepository
            .findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Venta no encontrada"
                )
            );

        // Verificar permiso de sucursal
        if (
            currentUser.getRole().name().equals("BRANCH") &&
            !currentUser.getBranch().equals(sale.getBranch())
        ) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "No tienes acceso a esta venta"
            );
        }
        return sale;
    }

    public Page<Sale> getAllSales(
        LocalDateTime from,
        LocalDateTime to,
        String branch,
        int page,
        int size,
        User currentUser
    ) {
        Pageable pageable = PageRequest.of(page, size);

        // Usuario BRANCH automáticamente filtra por su sucursal
        if (currentUser.getRole().name().equals("BRANCH")) {
            branch = currentUser.getBranch();
        }

        if (branch != null && from != null && to != null) {
            return saleRepository.findByBranchAndSoldAtBetween(
                branch,
                from,
                to,
                pageable
            );
        } else if (branch != null && from == null && to == null) {
            return saleRepository.findByBranch(branch, pageable);
        } else if (branch == null && from != null && to != null) {
            return saleRepository.findBySoldAtBetween(from, to, pageable);
        } else {
            return saleRepository.findAll(pageable);
        }
    }

    public Sale updateSale(String id, Sale updated, User currentUser) {
        Sale existing = getSaleById(id, currentUser); // ya valida sucursal y existencia
        // BRANCH no puede cambiar a otra sucursal
        if (
            currentUser.getRole().name().equals("BRANCH") &&
            !currentUser.getBranch().equals(updated.getBranch())
        ) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "No puedes modificar la sucursal a una diferente"
            );
        }
        // Actualizar campos editables
        existing.setSku(updated.getSku());
        existing.setUnits(updated.getUnits());
        existing.setPrice(updated.getPrice());
        existing.setBranch(updated.getBranch());
        existing.setSoldAt(updated.getSoldAt());
        return saleRepository.save(existing);
    }

    public void deleteSale(String id) {
        if (!saleRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Venta no encontrada"
            );
        }
        saleRepository.deleteById(id);
    }

    // Lanzar solicitud asíncrona de resumen
    public SummaryResponse requestWeeklySummary(
        SummaryRequest request,
        User currentUser
    ) {
        // Validar sucursal para BRANCH
        if (currentUser.getRole().name().equals("BRANCH")) {
            if (
                request.getBranch() == null ||
                !request.getBranch().equals(currentUser.getBranch())
            ) {
                throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Solo puedes generar resúmenes de tu propia sucursal"
                );
            }
        }

        String requestId =
            "req_" + UUID.randomUUID().toString().substring(0, 8);

        // Publicar evento para procesar en background
        eventPublisher.publishEvent(
            new ReportRequestedEvent(
                requestId,
                request.getFrom(),
                request.getTo(),
                request.getBranch(),
                request.getEmailTo()
            )
        );

        return new SummaryResponse(
            requestId,
            "PROCESSING",
            "Su solicitud de reporte está siendo procesada. Recibirá el resumen en " +
                request.getEmailTo() +
                " en unos momentos.",
            "30-60 segundos",
            LocalDateTime.now()
        );
    }
}
