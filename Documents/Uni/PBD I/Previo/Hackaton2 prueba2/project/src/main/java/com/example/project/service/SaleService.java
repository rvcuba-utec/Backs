package com.example.project.service;

import com.example.project.model.Sale;
import com.example.project.model.User;
import com.example.project.repository.SaleRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SaleService {

    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    public Sale createSale(Sale sale) {
        return saleRepository.save(sale);
    }

    public Sale getSaleById(String id) {
        return saleRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException("Venta no encontrada: " + id)
            );
    }

    // Método clave: filtra según el rol del usuario
    public List<Sale> getSalesForUser(
        User currentUser,
        LocalDate from,
        LocalDate to
    ) {
        if (currentUser.getRole().name().equals("BRANCH")) {
            return saleRepository.findByBranchAndSoldAtBetweenOrderBySoldAtDesc(
                currentUser.getBranch(),
                from,
                to
            );
        }
        return saleRepository.findBySoldAtBetweenOrderBySoldAtDesc(from, to);
    }

    public void deleteSale(String id) {
        if (!saleRepository.existsById(id)) {
            throw new RuntimeException("Venta no encontrada: " + id);
        }
        saleRepository.deleteById(id);
    }
}
