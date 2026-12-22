package com.juana.stock_api.dto;

public record StockResponse(
        Long productoId,
        String sku,
        String productoNombre,
        Long depositoId,
        String depsitoNombre,
        Integer cantidad
) {
}
