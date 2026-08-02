package com.example.POS_Sys.controller;

import java.util.HashMap;
import java.util.Map;

// import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// @CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController // @GetMapping @PostMapping @PutMapping @DeleteMapping......

public class UserController {
    @GetMapping("/user")
    public Map<String, Object> getUser(){
        Map<String, Object> user = new HashMap<>();

        user.put("id", 1);
        user.put("name", "Apoy");

        return user;
    }

    // @PostMapping("/user")
    // public Map<String, Object> createUser(@RequestBody Map<String, Object> body){
        
    //     Object fullname = body.get("fullname");
    //     Object phone = body.get("number");
    //     Object username = body.get("username");

    // }

    @PutMapping("/user")
    public String update(String name){
        return "Update Success";
    }
    
    @DeleteMapping("/user")
    public String delete(String name){
        return "Delete Success";
    }
}
