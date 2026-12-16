package com.juana.stock_api.service;

import com.juana.stock_api.model.Categoria;
import com.juana.stock_api.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Optional<Categoria> buscarPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    public Categoria crear(Categoria categoria) {
        categoria.setId(null);
        return categoriaRepository.save(categoria);
    }

    public Optional<Categoria> actualizar(Long id, Categoria datosNuevos) {
        Optional<Categoria> existente = buscarPorId(id);
        if (existente.isEmpty()) {
            return Optional.empty();
        }
        Categoria categoria = existente.get();
        categoria.setNombre(datosNuevos.getNombre());
        categoria.setDescripcion(datosNuevos.getDescripcion());
        return Optional.of(categoriaRepository.save(categoria));
    }

    public boolean eliminar(Long id) {
        if(!categoriaRepository.existsById(id)) {
            return false;
        }
        categoriaRepository.deleteById(id);
        return true;
    }
}
