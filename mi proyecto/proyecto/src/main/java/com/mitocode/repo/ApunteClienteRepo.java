package com.mitocode.repo;

import com.mitocode.model.ApunteCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApunteClienteRepo extends JpaRepository<ApunteCliente, Long> {

    // 🔹 Buscar apuntes por cliente (usando la relación)
    List<ApunteCliente> findByCliente_Id(Long clienteId);

    // 🔹 Buscar apuntes por título
    List<ApunteCliente> findByTituloContainingIgnoreCase(String titulo);
}

