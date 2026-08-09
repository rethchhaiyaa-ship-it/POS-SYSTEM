package com.example.POS_Sys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.POS_Sys.dtos.users.UserRequestDTO;
import com.example.POS_Sys.dtos.users.UserResponeDTO;
import com.example.POS_Sys.mappers.UserMapper;
import com.example.POS_Sys.models.User;
import com.example.POS_Sys.repositories.UserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper){
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    public List<UserResponeDTO> getAll(){
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    public UserResponeDTO getOne(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));
        return userMapper.toResponse(user);
    }

    public UserResponeDTO create(UserRequestDTO dto){
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("Email is already registered");
        }
        User user = userMapper.toEntity(dto);
        return userMapper.toResponse(userRepository.save(user));
    }

    public UserResponeDTO update(Long id, UserRequestDTO dto){
        if(!userRepository.existsById(id)){
            throw new EntityNotFoundException("User not found");
        }
        User user = userMapper.toEntity(dto);
        user.setId(id);
        return userMapper.toResponse(userRepository.save(user));
    }

    public void delete(Long id){
        if(!userRepository.existsById(id)){
            throw new EntityNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }
}
