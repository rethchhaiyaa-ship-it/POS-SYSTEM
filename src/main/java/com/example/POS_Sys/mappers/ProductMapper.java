package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.products.ProductRequestDTO;
import com.example.POS_Sys.dtos.products.ProductResponeDTO;
import com.example.POS_Sys.models.Product;
import com.example.POS_Sys.models.Category;
import com.example.POS_Sys.repositories.CategoryRepository;

import jakarta.persistence.EntityNotFoundException;

@Component
public class ProductMapper {
    private final CategoryRepository categoryRepository;

    public ProductMapper(CategoryRepository categoryRepository){
        this.categoryRepository = categoryRepository;
    }

    public Product toEntity(ProductRequestDTO dto){
        Product product = new Product();

        product.setProduct_name(dto.getProduct_name());
        product.setPrice(dto.getPrice());
        product.setCategory(resolveCategory(dto.getCategoryId()));

        return product;
    }
    public void updateEntity(Product product, ProductRequestDTO dto){
        product.setProduct_name(dto.getProduct_name());
        product.setPrice(dto.getPrice());
        product.setCategory(resolveCategory(dto.getCategoryId()));
    }

    public ProductResponeDTO toResponeDTO(Product product){
        ProductResponeDTO dto = new ProductResponeDTO();

        dto.setId(product.getId());
        dto.setProduct_name(product.getProduct_name());
        dto.setPrice(product.getPrice());

        Category category = product.getCategory();
        if(category != null){
            dto.setCategory_id(category.getId());
            dto.setCategory_name(category.getCategory_name());

        }
        return dto;
    }
    private Category resolveCategory(Long categoryId){
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
    }
}
