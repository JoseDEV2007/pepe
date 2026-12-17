package com.mitocode.repo;

import com.mitocode.model.Madrilla;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IMadrillaRepo extends JpaRepository<Madrilla, Integer> {

    // 🔹 Listar solamente las madrillas del cliente
    List<Madrilla> findByCliente_Id(Long clienteId);
}