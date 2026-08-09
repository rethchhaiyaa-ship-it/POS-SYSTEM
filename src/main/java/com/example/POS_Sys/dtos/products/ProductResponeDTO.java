package com.example.POS_Sys.dtos.products;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductResponeDTO {
    private Long id;

    private String product_name;

    private Long category_id;

    private String category_name;

    private BigDecimal price;
}
