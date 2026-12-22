package com.juana.stock_api.repository;

import com.juana.stock_api.model.Movimiento;
import com.juana.stock_api.model.TipoMovimiento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    @Query("""
            SELECT m FROM Movimiento m
            WHERE (:productoId IS NULL OR m.producto.id = :productoId)
              AND (:tipo IS NULL OR m.tipo = :tipo)
              AND m.fecha BETWEEN :desde AND :hasta
            """)
    Page<Movimiento> buscar(@Param("productoId") Long productoId,
                            @Param("tipo") TipoMovimiento tipo,
                            @Param("desde") LocalDateTime desde,
                            @Param("hasta") LocalDateTime hasta,
                            Pageable pageable);
}
