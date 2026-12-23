package com.juana.stock_api.service;

import com.juana.stock_api.dto.StockResponse;
import com.juana.stock_api.mapper.StockMapper;
import com.juana.stock_api.model.Stock;
import com.juana.stock_api.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final StockMapper stockMapper;

    @Transactional(readOnly = true)
    public List<StockResponse> consultar(Long productoId, Long depositoId) {
        List<Stock> stocks;
        if (productoId != null && depositoId != null) {
            stocks = stockRepository.findByProductoIdAndDepositoId(productoId, depositoId)
                    .map(List::of)
                    .orElse(List.of());
        } else if (productoId != null) {
            stocks = stockRepository.findByProductoId(productoId);
        } else if (depositoId != null) {
            stocks = stockRepository.findByDepositoId(depositoId);
        } else {
            stocks = stockRepository.findAll();
        }
        return stocks.stream().map(stockMapper::toResponse).toList();
    }
}
