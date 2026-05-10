package com.example.tarea5_20220851.entity;

import java.time.LocalDate;

public interface InvoiceDTO {
    Integer getInvoiceId();
    String getType();
    LocalDate getDate();
    String getCustomerName();
    Double getTotal();
}
