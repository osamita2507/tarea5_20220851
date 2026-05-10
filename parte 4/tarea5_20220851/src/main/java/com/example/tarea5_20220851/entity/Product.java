package com.example.tarea5_20220851.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer productId;

    @NotBlank(message = "Nombre requerido")
    @Column(name = "name",unique = true)
    private String productName;

    @NotNull(message = "Precio obligatorio")
    @DecimalMin(value = "0.1", message = "El precio debe ser mayor a 0")
    @Column(name = "price")
    private Double price;

    @NotNull(message = "Stock obligatorio")
    @Min(value = 0, message = "El stock debe ser mayor o igual a 0")
    @Digits(integer = 10, fraction = 0, message = "Debe ser un número entero")
    @Column(name = "stock")
    private Integer stock;

}
