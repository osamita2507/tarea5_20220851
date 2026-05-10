package com.example.tarea5_20220851.repository;

import com.example.tarea5_20220851.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    boolean existsByProductName(String productName);
    Product findByProductName(String productName);
}

