package com.example.POS_Sys.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.POS_Sys.models.Cashier;

public interface CashierRepository extends JpaRepository<Cashier, Long> {}
