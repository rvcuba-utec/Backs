package com.example.project.service;

import com.example.project.model.Sale;
import com.example.project.repository.SaleRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SaleService {

    private final SaleRepository saleRepository;

    public SaleService(SaleRepository saleRepository) {
        this.saleRepository = saleRepository;
    }

    // Create sales
    public Sale createSale(Sale sale) {
        return saleRepository.save(sale);
    }

    // Get sales
    public Sale getSaleById(String id) {
        return saleRepository
            .findById(id)
            .orElseThrow(() ->
                new RuntimeException("Sale not found with id: " + id)
            );
    }

    public List<Sale> getAllSales() {
        return saleRepository.findAll();
    }

    // Delete sales
    public void deleteSale(String id) {
        if (!saleRepository.existsById(id)) {
            throw new RuntimeException(
                "No se puede eliminar: Sale no encontrada con id: " + id
            );
        }
        saleRepository.deleteById(id);
    }
}
