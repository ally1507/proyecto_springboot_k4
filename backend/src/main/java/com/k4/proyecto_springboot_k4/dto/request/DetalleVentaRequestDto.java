package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DetalleVentaRequestDto(
        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        Integer cantidad,
        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        BigDecimal subtotal,
        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        Long productoId,
        @NotNull(message = "no puede ser un valor nulo")
        @Positive(message = "tiene que ser un valor positivo")
        Long ventaId
) {
}