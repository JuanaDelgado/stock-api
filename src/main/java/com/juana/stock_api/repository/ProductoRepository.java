package com.juana.stock_api.repository;

import com.juana.stock_api.model.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    boolean existsBySku(String sku);

    @Query("""
SELECT p FROM Producto p
WHERE (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
AND (:activo IS NULL OR p.activo = :activo)
AND LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
""")
    Page<Producto> buscar(@Param("categoriaId") Long categoriaId,
                          @Param("activo") Boolean activo,
                          @Param("nombre") String nombre,
                          Pageable pageable);
}
