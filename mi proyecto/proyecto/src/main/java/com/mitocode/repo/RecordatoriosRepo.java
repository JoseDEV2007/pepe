package com.mitocode.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mitocode.model.Recordatorios;
import java.util.Optional;

public interface RecordatoriosRepo extends JpaRepository<Recordatorios, Long> {
    Optional<Recordatorios> findByCliente_Id(Long clienteId);
}
