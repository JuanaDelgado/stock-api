package com.juana.stock_api.repository;

import com.juana.stock_api.model.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StockRespository extends JpaRepository<Stock, Long> {

    Optional<Stock> findByProductoIdAndDepositoId(Long productoId, Long depositoId);

    List<Stock> findByProductoId(Long productoId);

    List<Stock> findByDepositosId(Long depositoId);
}
