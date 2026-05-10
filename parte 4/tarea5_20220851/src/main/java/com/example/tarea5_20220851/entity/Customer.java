package com.example.tarea5_20220851.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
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

    @NotBlank(message = "Documento requerido")
    @Pattern(regexp = "\\d{8}|\\d{11}", message = "DNI debe tener 8 dígitos o RUC 11 dígitos")
    @Column(name = "document", nullable = false, unique = true)
    private String document;


    @NotBlank(message = "Tipo requerido")
    @Column(name = "document_type",  nullable = false)
    private String documentType;

}