package com.example.project.service;

import com.example.project.dto.ProductRequest;
import com.example.project.dto.ProductResponse;
import com.example.project.exception.ResourceNotFoundException;
import com.example.project.model.Product;
import com.example.project.repository.ProductRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    //get
    public List<ProductResponse> getAll() {
        return productRepository
            .findAll()
            .stream()
            .map(one -> modelMapper.map(one, ProductResponse.class))
            .toList();
    }

    //get
    public ProductResponse getById(Long id) {
        Product product = productRepository
            .findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Producto no encontrado")
            );
        return modelMapper.map(product, ProductResponse.class);
    }

    // create
    @Transactional
    public ProductResponse create(ProductRequest request) {
        Product product = modelMapper.map(request, Product.class);
        return modelMapper.map(
            productRepository.save(product),
            ProductResponse.class
        );
    }

    @Transactional
    public ProductResponse updateStock(Long id, Integer quantity) {
        Product product = productRepository
            .findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Producto no encontrado")
            );

        product.setStock(quantity);
        productRepository.save(product);

        return modelMapper.map(
            productRepository.save(product),
            ProductResponse.class
        );
    }
}
