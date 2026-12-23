package com.juana.stock_api.exception;

public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String sku, String deposito, int disponible, int pedido) {
        super(String.format("Stock insuficiente de %s en %s: hay %d y se pidieron %d",
                sku, deposito, disponible, pedido));
    }
}
