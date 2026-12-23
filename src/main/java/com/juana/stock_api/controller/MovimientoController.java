package com.juana.stock_api.controller;

import com.juana.stock_api.dto.EntradaRequest;
import com.juana.stock_api.dto.MovimientoResponse;
import com.juana.stock_api.dto.SalidaRequest;
import com.juana.stock_api.dto.TransferenciaRequest;
import com.juana.stock_api.model.TipoMovimiento;
import com.juana.stock_api.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping("/entradas")
    public ResponseEntity<MovimientoResponse> registrarEntrada(@Valid @RequestBody EntradaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.registrarEntrada(request));
    }

    @PostMapping("/salidas")
    public ResponseEntity<MovimientoResponse> registrarSalida(@Valid @RequestBody SalidaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.registrarSalida(request));
    }

    @PostMapping("/transferencias")
    public ResponseEntity<MovimientoResponse> registrarTransferencia(
            @Valid @RequestBody TransferenciaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(movimientoService.registrarTransferencia(request));
    }

    @GetMapping
    public ResponseEntity<Page<MovimientoResponse>> buscar(
            @RequestParam(required = false) Long productoId,
            @RequestParam(required = false) TipoMovimiento tipo,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime hasta,
            Pageable pageable) {
        return ResponseEntity.ok(movimientoService.buscar(productoId, tipo, desde, hasta, pageable));
    }
}
