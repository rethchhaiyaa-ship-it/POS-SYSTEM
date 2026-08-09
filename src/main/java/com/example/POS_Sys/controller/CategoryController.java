package com.example.POS_Sys.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.POS_Sys.dtos.categories.CategoryRequestDTO;
import com.example.POS_Sys.service.CategoryService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Category API")
@RequestMapping("/api/category")
@RestController
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @GetMapping
    public Map<String, Object> getall(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", categoryService.getAll());

        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", categoryService.getOne(id));

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody CategoryRequestDTO dto){
        return Map.of("message", "Category created successfully",
                      "data", categoryService.create(dto));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody CategoryRequestDTO dto){
        return Map.of("message", "Category updated successfully",
                      "data", categoryService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        categoryService.delete(id);
        return Map.of("message", "Category deleted successfully");
    }
}
