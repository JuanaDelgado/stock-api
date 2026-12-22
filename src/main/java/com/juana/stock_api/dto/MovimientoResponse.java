package com.juana.stock_api.dto;

import com.juana.stock_api.model.Producto;
import com.juana.stock_api.model.TipoMovimiento;

import java.time.LocalDateTime;

public record MovimientoResponse(
        Long id,
        TipoMovimiento tipo,
        Long productoId,
        String sku,
        String productoNombre,
        String depositoOrigen,
        String depositoDestino,
        Integer cantidad,
        LocalDateTime fecha,
        String motivo
) {
}
