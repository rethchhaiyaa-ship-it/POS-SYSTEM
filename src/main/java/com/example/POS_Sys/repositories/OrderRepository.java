package com.example.POS_Sys.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.POS_Sys.models.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {}
