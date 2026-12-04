package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record VentaRequestDto(

        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        BigDecimal total,

        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        Long cliente,

        @Positive(message = "tiene que ser un valor positivo")
        BigDecimal vueltos

) {
}