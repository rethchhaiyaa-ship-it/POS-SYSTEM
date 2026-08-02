package com.example.POS_Sys.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.catalog.CatalogException;
import com.example.POS_Sys.models.Category;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Category API")
@RequestMapping("/api/category")
@RestController
public class CategoryController {
    
    private final JdbcTemplate jdbcTemplate;
    public CategoryController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public Map<String, Object> getall(){
        String sql = "SELECT * FROM tb_categories";

        List<Category> category = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Category.class));

        Map<String, Object> respone = new HashMap<>();

        respone.put("status", "success");
        respone.put("data", category);

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody Category category){

        String sql = "INSERT INTO tb_categories(category_name) VALUES (?)";

        jdbcTemplate.update(sql, category.getCategory_name());

        return Map.of("message", "Insert Category successfully");
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody Category category){

        String sql = "UPDATE tb_categories SET category_name = ? WHERE category_id = ?";

        int row = jdbcTemplate.update(sql, category.getCategory_name(), id);

        if(row == 0){
            return Map.of("message", "category not found");
        }
        return Map.of("message", "update category successful");
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        String sql = "DELETE FROM tb_categories WHERE category_id = ?";

        int row = jdbcTemplate.update(sql, id);

        if(row == 0){
            return Map.of("message", "Category not found");
        }
        return Map.of("message", "Delete Category successful"); 
    }

}
