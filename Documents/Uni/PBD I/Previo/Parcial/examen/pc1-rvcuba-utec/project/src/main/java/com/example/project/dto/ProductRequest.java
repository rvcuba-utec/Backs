package com.example.project.dto;

import com.example.project.enums.CategoryBook;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
public class ProductRequest {

    @Size(min = 3, max = 100)
    private String title;

    @Size(max = 500)
    private String description;

    private CategoryBook category;

    @Min(0)
    private BigDecimal price;

    @Min(1)
    private Integer stock;
}
