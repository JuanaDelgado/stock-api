package com.juana.stock_api.repository;

import com.juana.stock_api.model.Deposito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepositoRepository extends JpaRepository<Deposito, Long> {

    boolean existsByNombre(String nombre);
}
