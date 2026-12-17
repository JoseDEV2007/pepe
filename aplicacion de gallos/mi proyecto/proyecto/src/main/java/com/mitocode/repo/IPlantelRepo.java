
        package com.mitocode.repo;

import com.mitocode.model.Plantel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface IPlantelRepo extends JpaRepository<Plantel, Long> {

    // ============================================================
    // BUSCAR ESTADO DE UN ANIMAL
    // ============================================================

    Optional<Plantel> findByCliente_IdAndClaveEstado(
            Long clienteId,
            String claveEstado
    );

    // ============================================================
    // LISTAR ESTADOS DE UN CLIENTE
    // ============================================================

    List<Plantel> findByCliente_Id(
            Long clienteId
    );
}
