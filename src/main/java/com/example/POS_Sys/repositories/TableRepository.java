package com.example.POS_Sys.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.POS_Sys.models.Table;

public interface TableRepository extends JpaRepository<Table, Long>{}
