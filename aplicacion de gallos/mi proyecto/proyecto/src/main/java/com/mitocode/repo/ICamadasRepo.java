package com.mitocode.repo;

import com.mitocode.model.Camadas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ICamadasRepo extends JpaRepository<Camadas, Integer> {

    // 🔹 Listar las camadas de un cliente
    List<Camadas> findByCliente_Id(Long clienteId);
}