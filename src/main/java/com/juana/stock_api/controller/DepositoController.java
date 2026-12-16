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
    //Que seria ResponseEntity
    public ResponseEntity<List<Deposito>> listar() {
        //Ok seria un estado?
        return ResponseEntity.ok(depositoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Deposito> buscarPorId(@PathVariable Long id) {
        Optional<Deposito> deposito = depositoService.buscarPorId(id);
        if (deposito.isPresent()) {
            //Estoy obteniendo el deposito?
            return ResponseEntity.ok(deposito.get());
        }
        //que significa build? notfound es un estado?
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Deposito> crear(@Valid @RequestBody Deposito deposito) {
        Deposito creada = depositoService.crear(deposito);
        //Explicacion de esta linea, creo que igual entiendo un poco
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
        //no entiendo muy bien este if su funcion. O sea si lo elimina no content??
        if (depositoService.eliminar(id)) {
            //que significa noContent, me imagino que un estado
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
