package com.juana.stock_api.controller;

import com.juana.stock_api.model.Deposito;
import com.juana.stock_api.service.DepositoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
        Optional<Deposito> deposito = depositoService.buscarPorId(id);
        if (deposito.isPresent()) {
            return ResponseEntity.ok(deposito.get());
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Deposito> crear(@Valid @RequestBody Deposito deposito) {
        Deposito creada = depositoService.crear(deposito);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Deposito> actualizar(@PathVariable Long id, @Valid @RequestBody Deposito datosNuevos) {
        Optional<Deposito> actualizada = depositoService.actualizar(id, datosNuevos);
        if (actualizada.isPresent()) {
            return ResponseEntity.ok(actualizada.get());
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (depositoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
