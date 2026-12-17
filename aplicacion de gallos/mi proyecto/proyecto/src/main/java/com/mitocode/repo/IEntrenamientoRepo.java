package com.mitocode.repo;

import com.mitocode.model.Entrenamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IEntrenamientoRepo
        extends JpaRepository<Entrenamiento, Long> {

    // ============================================================
    // BUSCAR POR PLACA
    // ============================================================

    List<Entrenamiento> findByPlaca(String placa);


    // ============================================================
    // BUSCAR ENTRENAMIENTOS POR CLIENTE
    // ============================================================

    List<Entrenamiento> findByCliente_Id(Long clienteId);
}