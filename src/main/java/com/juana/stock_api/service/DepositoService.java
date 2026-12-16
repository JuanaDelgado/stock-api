package com.juana.stock_api.service;

import com.juana.stock_api.model.Deposito;
import com.juana.stock_api.repository.DepositoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepositoService {

    private final DepositoRepository depositoRepository;

    public List<Deposito> listar() {
        return depositoRepository.findAll();
    }

    public Optional<Deposito> buscarPorId(Long id) {
        return depositoRepository.findById(id);
    }

    public Deposito crear(Deposito deposito) {
        //esta linea no entiendo muy bien su funcion
        deposito.setId(null);
        return depositoRepository.save(deposito);
    }

    public Optional<Deposito> actualizar(Long id, Deposito datosNuevos) {
        Optional<Deposito> existente = buscarPorId(id);
        if (existente.isEmpty()) {
            //Devuelvo vacio?
            return Optional.empty();
        }
        //que hace esta linea?
        Deposito deposito = existente.get();
        deposito.setNombre(datosNuevos.getNombre());
        deposito.setDireccion(datosNuevos.getDireccion());
        //que es of...?
        return Optional.of(depositoRepository.save(deposito));
    }

    public boolean eliminar(Long id) {
        //si deposito es distinto a existir?
        if (!depositoRepository.existsById(id)) {
            return false;
        }
        depositoRepository.deleteById(id);
        return true;
    }
}
