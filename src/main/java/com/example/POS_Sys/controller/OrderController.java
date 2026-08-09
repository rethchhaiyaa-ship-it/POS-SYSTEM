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

import com.example.POS_Sys.dtos.orders.OrderRequestDTO;
import com.example.POS_Sys.service.OrderService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Order API", description = "Manage orders")
@RequestMapping("/order")
@RestController
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService = orderService;
    }

    @GetMapping
    public Map<String, Object> getAll(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "Success");
        respone.put("data", orderService.getAll());
        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "Success");
        respone.put("data", orderService.getOne(id));
        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody OrderRequestDTO dto){
        return Map.of("message", "Order created successfully",
                      "data", orderService.create(dto));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody OrderRequestDTO dto){
        return Map.of("message", "Order updated successfully",
                      "data", orderService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        orderService.delete(id);
        return Map.of("message", "Order deleted successfully");
    }
}
