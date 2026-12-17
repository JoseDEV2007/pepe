package com.mitocode.service;

import com.mitocode.model.ApunteCliente;
import java.util.List;

public interface IApunteClienteService {

    // 🔹 Listar apuntes de un cliente
    List<ApunteCliente> listarApuntesPorCliente(Long clienteId);

    // 🔹 Guardar un nuevo apunte
    ApunteCliente guardarApunte(ApunteCliente apunte);

    // 🔹 Buscar un apunte por ID
    ApunteCliente obtenerApuntePorId(Long id);

    // 🔹 Eliminar un apunte por ID
    void eliminarApunte(Long id);

    // 🔹 Editar un apunte existente
    ApunteCliente actualizarApunte(Long id, ApunteCliente apunteActualizado);
}
