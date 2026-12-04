package com.k4.proyecto_springboot_k4.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "venta")
@Setter @Getter
@AllArgsConstructor @NoArgsConstructor
public class Venta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private BigDecimal total;
    @Column(nullable = false)
    private Long cliente;
    @Column(nullable = false)
    private BigDecimal vueltos;
}