package com.example.POS_Sys.dtos.users;

import com.example.POS_Sys.enums.UserRole;

import lombok.Data;

@Data
public class UserResponeDTO {
    private Long id;

    private String email;

    private UserRole role;
}
