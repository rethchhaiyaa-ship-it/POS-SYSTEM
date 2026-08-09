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

import com.example.POS_Sys.dtos.cashiers.CashierRequestDTO;
import com.example.POS_Sys.service.CashierService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Cashier API")
@RestController
@RequestMapping("/cashier")
public class CashierController {

    private final CashierService cashierService;

    public CashierController(CashierService cashierService){
        this.cashierService = cashierService;
    }

    @GetMapping
    public Map<String, Object> getall(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", cashierService.getAll());

        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", cashierService.getOne(id));

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody CashierRequestDTO dto){
        return Map.of("message", "Cashier created successfully",
                      "data", cashierService.create(dto));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody CashierRequestDTO dto){
        return Map.of("message", "Cashier updated successfully",
                      "data", cashierService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        cashierService.delete(id);
        return Map.of("message", "Cashier deleted successfully");
    }
}
