package com.example.POS_Sys.mappers;

import org.springframework.stereotype.Component;

import com.example.POS_Sys.dtos.users.UserRequestDTO;
import com.example.POS_Sys.dtos.users.UserResponeDTO;
import com.example.POS_Sys.models.User;

@Component
public class UserMapper {

    public User toEntity(UserRequestDTO dto){
        User user = new User();

        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        return user;
    }

    public UserResponeDTO toResponse(User user){
        UserResponeDTO dto = new UserResponeDTO();

        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());

        return dto;
    }
}
