package com.juana.stock_api.mapper;

import com.juana.stock_api.dto.MovimientoResponse;
import com.juana.stock_api.model.Deposito;
import com.juana.stock_api.model.Movimiento;
import org.springframework.stereotype.Component;

@Component
public class MovimientoMapper {

    public MovimientoResponse toResponse(Movimiento movimiento) {
        return new MovimientoResponse(
                movimiento.getId(),
                movimiento.getTipo(),
                movimiento.getProducto().getId(),
                movimiento.getProducto().getSku(),
                movimiento.getProducto().getNombre(),
                nombreDe(movimiento.getDepositoOrigen()),
                nombreDe(movimiento.getDepositoDestino()),
                movimiento.getCantidad(),
                movimiento.getFecha(),
                movimiento.getMotivo()
        );
    }

    private String nombreDe(Deposito deposito) {
        return (deposito == null) ? null : deposito.getNombre();
    }
}
