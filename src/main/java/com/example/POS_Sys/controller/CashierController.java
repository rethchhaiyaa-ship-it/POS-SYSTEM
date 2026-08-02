package com.example.POS_Sys.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;

// import io.swagger.v3.oas.annotations.parameters.RequestBody;
@Tag(name = "Cashier API")
@RestController
@RequestMapping("/cashier")
public class CashierController {
    
    private final JdbcTemplate jdbcTemplate;

    public CashierController(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    //for get data
    @GetMapping("/cashier")
    public Map<String, Object> getall(){
        String sql = "SELECT * FROM tb_cashiers";
        List<Map<String, Object>> cashier = jdbcTemplate.queryForList(sql);

        Map<String, Object> respone = new HashMap<>();

        respone.put("status", "success");
        respone.put("data", cashier);

        return respone;
    }

    //for input data or create data
    @PostMapping("/cashier")
    public Map<String, Object> create(@RequestBody Map<String, Object> body){
        Object f = body.get("fullname");
        Object p = body.get("phone");
        Object u = body.get("username");

        // System.out.println(fullname);
        // System.out.println(phone);
        // System.out.println(username);

        String sqp = "INSERT INTO tb_cashiers (fullname, phone, username) VALUES (?, ?, ?)";

        //debuging

        jdbcTemplate.update(sqp, f, p, u);
        
        // System.out.println("Fullname: " + f);
        // System.out.println("Phone: " + p);
        // System.out.println("Username: " + u);
        // System.out.println(row);

        return Map.of("message", "Cashiser insert successful");
    }

    //for update data
    @PutMapping("/cashier/{id}")
    public Map<String, Object> update(@RequestBody Map<String, Object> body, @PathVariable Long id){

        String fullname = (String) body.get("fullname");
        String phone = (String) body.get("phone");
        String username = (String) body.get("username");

        String sql = "UPDATE tb_cashiers SET fullname = ?, phone = ?, username = ? WHERE cashier_id = ?";

        int row = jdbcTemplate.update(sql, fullname, phone, username, id);

        if(row == 0){
            return Map.of("message", "Cashier not found");
        }
        return Map.of("message", "Update successfully");

    }

    //for Delete data
    @DeleteMapping("/cashier/{id}")
    public Map<String, Object> delete(@PathVariable Long id){
        String sql = "DELETE FROM tb_cashiers WHERE cashier_id = ?";

        int row = jdbcTemplate.update(sql, id);
        
        if(row == 0){
             return Map.of("message :", "Cashier not found");
        }

        return Map.of("message :", "Cashier deleted successfully");
    }
}