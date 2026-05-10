package com.example.tarea5_20220851.repository;

import com.example.tarea5_20220851.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    boolean existsByDocument(String document);
    Customer findByDocument(String document);
}

