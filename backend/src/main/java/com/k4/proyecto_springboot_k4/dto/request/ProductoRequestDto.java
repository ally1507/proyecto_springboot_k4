package com.k4.proyecto_springboot_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "datos para crear el producto")
public record ProductoRequestDto(

        @Schema(description = "Nombre del producto", example = "Laptop Gamer")
        @NotBlank
        @Size(max = 50)
        String nombre,

        @Schema(description = "Marca del producto", example = "Asus")
        @NotBlank
        @Size(max = 50)
        String marca,

        @Schema(description = "Precio de compra", example = "470")
        @NotNull
        @Positive
        BigDecimal precioCompra,

        @Schema(description = "Precio de venta", example = "1500")
        @NotNull
        @Positive
        BigDecimal precioVenta,

        @Schema(description = "Stock del producto", example = "100")
        @Digits(integer = 5, fraction = 0, message = "no se aceptan stock de mas de 5 digitos")
        @Max(value = 99999, message = "no se aceptan stock de mas de 5 digitos")
        @NotNull(message = "El stock no puede ser nulo")
        @PositiveOrZero(message = "El stock debe ser positivo o cero")
        Integer stock

) {
}