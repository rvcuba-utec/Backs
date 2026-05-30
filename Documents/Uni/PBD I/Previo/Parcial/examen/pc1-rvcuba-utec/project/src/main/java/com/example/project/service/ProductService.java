package com.example.project.service;

import com.example.project.dto.ProductRequest;
import com.example.project.dto.ProductResponse;
import com.example.project.model.Order;
import com.example.project.model.Product;
import com.example.project.repository.ProductRepository;
import java.awt.print.Pageable;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        Page<Product> productsPage = productRepository.findAll(pageable);

        return productsPage.map(product ->
            modelMapper.map(product, ProductResponse.class)
        );
    }

    public ProductResponse createOrder(ProductRequest request) {
        Product product = modelMapper.map(request, Product.class);
        return modelMapper.map(
            productRepository.save(product),
            ProductResponse.class
        );
    }
}
