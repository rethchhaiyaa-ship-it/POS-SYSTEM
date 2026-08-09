package com.example.POS_Sys.dtos.categories;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CategoryRequestDTO {
    @NotBlank(message = "Category name is required")
    @Size(max = 100, message = "Category must not exceed 100 characters")
    private String category_name;
}
