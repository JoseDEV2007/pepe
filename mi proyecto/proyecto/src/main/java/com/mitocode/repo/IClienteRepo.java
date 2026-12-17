package com.mitocode.repo;

import com.mitocode.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IClienteRepo extends JpaRepository<Cliente, Long> {

    // Buscar cliente por correo
    Optional<Cliente> findByCorreo(String correo);

    // Buscar cliente por código de recuperación
    Optional<Cliente> findByCodigoRecuperacion(String codigoRecuperacion);
}