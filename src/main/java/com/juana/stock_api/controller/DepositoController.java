package com.juana.stock_api.controller;

import com.juana.stock_api.model.Deposito;
import com.juana.stock_api.service.DepositoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/depositos")
@RequiredArgsConstructor
public class DepositoController {

    private final DepositoService depositoService;

    @GetMapping
    public ResponseEntity<List<Deposito>> listar() {
        return ResponseEntity.ok(depositoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Deposito> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(depositoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Deposito> crear(@Valid @RequestBody Deposito deposito) {
        return ResponseEntity.status(HttpStatus.CREATED).body(depositoService.crear(deposito));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Deposito> actualizar(@PathVariable Long id, @Valid @RequestBody Deposito datosNuevos) {
        return ResponseEntity.ok(depositoService.actualizar(id, datosNuevos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        depositoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
