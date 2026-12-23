package com.juana.stock_api.controller;

import com.juana.stock_api.dto.StockResponse;
import com.juana.stock_api.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @GetMapping
    public ResponseEntity<List<StockResponse>> consultar(
            @RequestParam(required = false) Long productoId,
            @RequestParam(required = false) Long depositoId
    ) {
        return ResponseEntity.ok(stockService.consultar(productoId, depositoId));
    }
}
