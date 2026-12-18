package com.juana.stock_api.service;

import com.juana.stock_api.exception.RecursoDuplicadoException;
import com.juana.stock_api.exception.RecursoNoEncontradoException;
import com.juana.stock_api.model.Deposito;
import com.juana.stock_api.repository.DepositoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepositoService {

    private final DepositoRepository depositoRepository;

    public List<Deposito> listar() {
        return depositoRepository.findAll();
    }

    public Deposito buscarPorId(Long id) {
        return depositoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el depósito con id " + id));
    }

    public Deposito crear(Deposito deposito) {
        if (depositoRepository.existsByNombre(deposito.getNombre())) {
            throw new RecursoDuplicadoException("Ya existe un depósito llamado " + deposito.getNombre());
        }
        deposito.setId(null);
        return depositoRepository.save(deposito);
    }

    public Deposito actualizar(Long id, Deposito datosNuevos) {
        Deposito deposito = buscarPorId(id);
        boolean cambioElNombre = !deposito.getNombre().equals(datosNuevos.getNombre());
        if(cambioElNombre && depositoRepository.existsByNombre(datosNuevos.getNombre())) {
            throw new RecursoDuplicadoException("Ya existe un depósito llamado " + datosNuevos.getNombre());
        }
        deposito.setNombre(datosNuevos.getNombre());
        deposito.setDireccion(datosNuevos.getDireccion());
        return depositoRepository.save(deposito);
    }

    public void eliminar(Long id) {
        Deposito deposito = buscarPorId(id);
        depositoRepository.delete(deposito);
    }
}
