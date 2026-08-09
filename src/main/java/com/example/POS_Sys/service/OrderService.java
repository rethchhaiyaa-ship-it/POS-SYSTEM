package com.example.POS_Sys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.POS_Sys.dtos.orders.OrderRequestDTO;
import com.example.POS_Sys.dtos.orders.OrderResponeDTO;
import com.example.POS_Sys.mappers.OrderMapper;
import com.example.POS_Sys.models.Order;
import com.example.POS_Sys.repositories.OrderRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderRepository orderRepository, OrderMapper orderMapper){
        this.orderRepository = orderRepository;
        this.orderMapper = orderMapper;
    }

    public List<OrderResponeDTO> getAll(){
        return orderRepository.findAll().stream()
                .map(orderMapper::toResponse)
                .toList();
    }

    public OrderResponeDTO getOne(Long id){
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Order not found"));
        return orderMapper.toResponse(order);
    }

    public OrderResponeDTO create(OrderRequestDTO dto){
        Order order = orderMapper.toEntity(dto);
        return orderMapper.toResponse(orderRepository.save(order));
    }

    public OrderResponeDTO update(Long id, OrderRequestDTO dto){
        if(!orderRepository.existsById(id)){
            throw new EntityNotFoundException("Order not found");
        }
        Order order = orderMapper.toEntity(dto);
        order.setId(id);
        return orderMapper.toResponse(orderRepository.save(order));
    }

    public void delete(Long id){
        if(!orderRepository.existsById(id)){
            throw new EntityNotFoundException("Order not found");
        }
        orderRepository.deleteById(id);
    }
}
