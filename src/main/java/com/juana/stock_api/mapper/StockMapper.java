package com.juana.stock_api.mapper;

import com.juana.stock_api.dto.StockResponse;
import com.juana.stock_api.model.Stock;
import org.springframework.stereotype.Component;

@Component
public class StockMapper {

    public StockResponse toResponse(Stock stock) {
        return new StockResponse(
                stock.getProducto().getId(),
                stock.getProducto().getSku(),
                stock.getProducto().getNombre(),
                stock.getDeposito().getId(),
                stock.getDeposito().getNombre(),
                stock.getCantidad()
        );
    }
}
