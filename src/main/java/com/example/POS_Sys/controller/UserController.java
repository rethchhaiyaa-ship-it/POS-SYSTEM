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

import com.example.POS_Sys.dtos.users.UserRequestDTO;
import com.example.POS_Sys.service.UserService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "User API", description = "Manage system users")
@RequestMapping("/user")
@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public Map<String, Object> getall(){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", userService.getAll());

        return respone;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id){
        Map<String, Object> respone = new HashMap<>();
        respone.put("status", "success");
        respone.put("data", userService.getOne(id));

        return respone;
    }

    @PostMapping
    public Map<String, Object> create(@Valid @RequestBody UserRequestDTO dto){
        return Map.of("message", "User created successfully",
                      "data", userService.create(dto));
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Long id, @Valid @RequestBody UserRequestDTO dto){
        return Map.of("message", "User updated successfully",
                      "data", userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        userService.delete(id);
        return Map.of("message", "User deleted successfully");
    }
}
