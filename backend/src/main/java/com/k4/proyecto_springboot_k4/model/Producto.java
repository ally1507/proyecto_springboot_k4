package com.k4.proyecto_springboot_k4.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "producto")
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 50)
    private String nombre;
    @Column(nullable = false, length = 50)
    private String marca;
    @Column(nullable = false, name = "precio_compra")
    private BigDecimal precioCompra;
    @Column(nullable = false, name = "precio_venta")
    private BigDecimal precioVenta;
    @Column(nullable = false)
    private Integer stock;
}