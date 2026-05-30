package com.example.project.dto;

import com.example.project.enums.CategoryBook;
import com.example.project.enums.StatusProduct;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ProductResponse {

    private Long id;

    private String title;

    private CategoryBook category;

    private BigDecimal price;

    private Integer stock;

    private StatusProduct status;
}
