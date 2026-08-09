package com.example.POS_Sys.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.POS_Sys.models.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{}