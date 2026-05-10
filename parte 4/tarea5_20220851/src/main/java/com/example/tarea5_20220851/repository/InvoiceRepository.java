package com.example.tarea5_20220851.repository;

import com.example.tarea5_20220851.entity.Invoice;
import com.example.tarea5_20220851.entity.InvoiceDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Integer> {

    @Query(value = "SELECT i.id as invoiceId, i.type as type, i.date as date, c.name as customerName, SUM(d.quantity * d.price) as total " +
            "FROM invoice i " +
            "JOIN customer c ON i.customer_id = c.id " +
            "JOIN invoice_detail d ON d.invoice_id = i.id " +
            "GROUP BY i.id, i.type, i.date, c.name",
            nativeQuery = true)
    List<InvoiceDTO> listarComprobantesConTotal();



}
