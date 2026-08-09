package com.example.POS_Sys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.POS_Sys.dtos.categories.CategoryRequestDTO;
import com.example.POS_Sys.dtos.categories.CategoryResponeDTO;
import com.example.POS_Sys.mappers.CategoryMapper;
import com.example.POS_Sys.models.Category;
import com.example.POS_Sys.repositories.CategoryRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper){
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    public List<CategoryResponeDTO> getAll(){
        return categoryRepository.findAll().stream()
                .map(categoryMapper::toResponse)
                .toList();
    }

    public CategoryResponeDTO getOne(Long id){
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    public CategoryResponeDTO create(CategoryRequestDTO dto){
        Category category = categoryMapper.toEntity(dto);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    public CategoryResponeDTO update(Long id, CategoryRequestDTO dto){
        if(!categoryRepository.existsById(id)){
            throw new EntityNotFoundException("Category not found");
        }
        Category category = categoryMapper.toEntity(dto);
        category.setId(id);
        return categoryMapper.toResponse(categoryRepository.save(category));
    }

    public void delete(Long id){
        if(!categoryRepository.existsById(id)){
            throw new EntityNotFoundException("Category not found");
        }
        categoryRepository.deleteById(id);
    }
}
