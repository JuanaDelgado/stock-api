package com.juana.stock_api.service;

import com.juana.stock_api.exception.RecursoDuplicadoException;
import com.juana.stock_api.exception.RecursoNoEncontradoException;
import com.juana.stock_api.model.Categoria;
import com.juana.stock_api.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria buscarPorId(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la categoria con id " + id));
    }

    public Categoria crear(Categoria categoria) {
        if (categoriaRepository.existsByNombre(categoria.getNombre())) {
            throw new RecursoDuplicadoException("Ya existe una categoría llamada " + categoria.getNombre());
        }
        categoria.setId(null);
        return categoriaRepository.save(categoria);
    }

    public Categoria actualizar(Long id, Categoria datosNuevos) {
        Categoria categoria = buscarPorId(id);
        boolean cambioElNombre = !categoria.getNombre().equals(datosNuevos.getNombre());
        if(cambioElNombre && categoriaRepository.existsByNombre(datosNuevos.getNombre())) {
            throw new RecursoDuplicadoException("Ya existe una categoría llamada " + datosNuevos.getNombre());
        }
        categoria.setNombre(datosNuevos.getNombre());
        categoria.setDescripcion(datosNuevos.getDescripcion());
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Long id) {
        Categoria categoria = buscarPorId(id);
        categoriaRepository.delete(categoria);
    }
}
