package com.example.POS_Sys.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/*
    Method post, get, put, delete
*/
@RequestMapping("/")
@RestController
public class ProductController {

    @GetMapping("/product")
    public Map<String, Object> getProduct(){
        Map<String, Object> product = new HashMap<>();

        product.put("id", 2);
        product.put("name", "Coca");

        return product;
    }

    @PostMapping("/product")
    public String create(String name){
        return "Create Success";
    }

    @PutMapping("/product")
    public String update(String name){
        return "Update Success";
    }

    @DeleteMapping("/product")
    public String delete(String name){
        return "Delete Success";
    }


}
