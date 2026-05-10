package com.example.tarea5_20220851.repository;

import com.example.tarea5_20220851.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {
}
