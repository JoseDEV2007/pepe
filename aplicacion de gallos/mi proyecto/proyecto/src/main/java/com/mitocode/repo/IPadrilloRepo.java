package com.mitocode.repo;

import com.mitocode.model.Padrillo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IPadrilloRepo extends JpaRepository<Padrillo, Integer> {

    // ============================================================
    // LISTAR PADRILLOS POR CLIENTE
    // ============================================================

    List<Padrillo> findByCliente_Id(Long clienteId);
}