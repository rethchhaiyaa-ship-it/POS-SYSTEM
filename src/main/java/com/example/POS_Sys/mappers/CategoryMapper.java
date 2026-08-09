package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.categories.CategoryRequestDTO;
import com.example.POS_Sys.dtos.categories.CategoryResponeDTO;
import com.example.POS_Sys.models.Category;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO dto){
        Category category = new Category();

        category.setCategory_name(dto.getCategory_name());

        return category;
    }

    public CategoryResponeDTO toResponse(Category category){
        CategoryResponeDTO dto = new CategoryResponeDTO();

        dto.setId(category.getId());
        dto.setCategory_name(category.getCategory_name());

        return dto;
    }
}
