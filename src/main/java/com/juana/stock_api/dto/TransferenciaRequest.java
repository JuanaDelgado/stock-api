package com.juana.stock_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record TransferenciaRequest(
        @NotNull(message = "El producto es obligatorio")
        Long productoId,

        @NotNull(message = "El depósito de origen es obligatorio")
        Long depositoOrigenId,

        @NotNull(message = "El depósito de destino es obligatorio")
        Long depositoDestinoId,

        @NotNull(message = "La cantidad es obligatoria")
        @Positive(message = "La cantidad tiene que ser mayor a 0")
        Integer cantidad,

        @Size(max = 255, message = "El motivo tiene como máximo 255 caracteres")
        String motivo
) {
}
