package com.juana.stock_api.service;

import com.juana.stock_api.dto.ProductoRequest;
import com.juana.stock_api.dto.ProductoResponse;
import com.juana.stock_api.exception.RecursoDuplicadoException;
import com.juana.stock_api.exception.RecursoNoEncontradoException;
import com.juana.stock_api.mapper.ProductoMapper;
import com.juana.stock_api.model.Categoria;
import com.juana.stock_api.model.Producto;
import com.juana.stock_api.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaService categoriaService;
    private final ProductoMapper productoMapper;

    @Transactional
    public ProductoResponse crear (ProductoRequest request) {
        if (productoRepository.existsBySku(request.sku())) {
            throw new RecursoDuplicadoException("Ya existe un producto con el SKU " + request.sku());
        }
        Categoria categoria = categoriaService.buscarPorId(request.categoriaId());
        Producto producto = new Producto(null, request.sku(), request.nombre(), request.descripcion(), request.precio(), request.stockMinimo(), true, categoria);
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con id " + id));
    }

    public ProductoResponse buscarPorId(Long id) {
        return productoMapper.toResponse(obtener(id));
    }

    public Page<ProductoResponse> buscar(Long categoriaId, Boolean activo, String nombre, Pageable pageable) {
        String filtroNombre = (nombre == null) ? "" : nombre;
        return productoRepository.buscar(categoriaId, activo, filtroNombre, pageable)
                .map(productoMapper::toResponse);
    }

    @Transactional
    public ProductoResponse actualizar(Long id, ProductoRequest request) {
        Producto producto = obtener(id);
        boolean cambioElSku = !producto.getSku().equals(request.sku());
        if (cambioElSku && productoRepository.existsBySku(request.sku())) {
            throw new RecursoDuplicadoException("Ya existe un producto con el SKU " + request.sku());
        }
        producto.setSku(request.sku());
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setStockMinimo(request.stockMinimo());
        producto.setCategoria(categoriaService.buscarPorId(request.categoriaId()));
        return productoMapper.toResponse(productoRepository.save(producto));
    }

    @Transactional
    public void desactivar(Long id) {
        Producto producto = obtener(id);
        producto.setActivo(false);
    }
}
