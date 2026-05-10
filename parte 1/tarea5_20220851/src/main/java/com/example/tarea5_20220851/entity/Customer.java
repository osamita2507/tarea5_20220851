package com.example.tarea5_20220851.entity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer customerId;

    @Column(name = "name")
    private String customerName;

    @Column(name = "document",unique = true)
    private String document;

    @Column(name = "document_type")
    private String documentType;

}