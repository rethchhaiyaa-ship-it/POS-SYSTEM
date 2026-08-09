package com.example.POS_Sys.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.POS_Sys.models.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{}