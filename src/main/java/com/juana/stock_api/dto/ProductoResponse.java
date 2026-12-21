package com.juana.stock_api.dto;

import java.math.BigDecimal;

public record ProductoResponse(
        Long id,
        String sku,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer stockMinimo,
        Boolean activo,
        Long categoriaId,
        String categoriaNombre
) {
}
