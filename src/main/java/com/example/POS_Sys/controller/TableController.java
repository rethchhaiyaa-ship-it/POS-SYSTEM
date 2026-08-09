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

import com.example.POS_Sys.dtos.tables.TableRequestDTO;
import com.example.POS_Sys.service.TableService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Tbale", description = "Mange dining table")
@RequestMapping("/table")
@RestController
public class TableController {

    private final TableService tableService;

    public TableController(TableService tableService){
        this.tableService = tableService;
    }

    @GetMapping
    public Map<String, Object> getall(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "Success");
        respone.put("data", tableService.getAll());

        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "Success");
        respone.put("data", tableService.getOne(id));

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody TableRequestDTO dto){
        return Map.of("message", "Table created successfully",
                      "data", tableService.create(dto));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody TableRequestDTO dto){
        return Map.of("message", "Table updated successfully",
                      "data", tableService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        tableService.delete(id);
        return Map.of("message", "Table deleted successfully");
    }
}
