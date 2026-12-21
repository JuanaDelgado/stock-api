package com.juana.stock_api.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ProductoRequest(
        @NotBlank(message = "El SKU es obligatorio")
        @Size(max = 30, message = "El SKU tiene como máximo 30 caracteres")
        String sku,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 120, message = "El nombre tiene como máximo 120 caracteres")
        String nombre,

        @Size(max = 255, message = "La descripción tiene como máximo 2555 caracteres")
        String descripcion,

        @NotNull(message = "El precio es obligatorio")
        @DecimalMin(value = "0.01", message = "El precio tiene que ser mayor a 0")
        @Digits(integer = 10, fraction = 2, message = "El precio tiene hasta 10 enteron y 2 deimales")
        BigDecimal precio,

        @NotNull(message = "El stock mínimo es obligatorio")
        @PositiveOrZero(message = "El stock mínimo no puede ser negativo")
        Integer stockMinimo,

        @NotNull(message = "La categoría es obligatoria")
        Long categoriaId
) {
}
