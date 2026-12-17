package com.mitocode.service.impl;

import com.mitocode.model.ApunteCliente;
import com.mitocode.repo.ApunteClienteRepo;
import com.mitocode.service.IApunteClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApunteClienteServiceImpl implements IApunteClienteService {

    @Autowired
    private ApunteClienteRepo apunteClienteRepo;

    @Override
    public List<ApunteCliente> listarApuntesPorCliente(Long clienteId) {
        return apunteClienteRepo.findByCliente_Id(clienteId);
    }

    @Override
    public ApunteCliente guardarApunte(ApunteCliente apunte) {
        return apunteClienteRepo.save(apunte);
    }

    @Override
    public ApunteCliente obtenerApuntePorId(Long id) {
        return apunteClienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Apunte no encontrado con id " + id));
    }

    @Override
    public void eliminarApunte(Long id) {
        apunteClienteRepo.deleteById(id);
    }

    @Override
    public ApunteCliente actualizarApunte(Long id, ApunteCliente apunteActualizado) {
        // Buscar el apunte existente
        ApunteCliente apunteExistente = apunteClienteRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Apunte no encontrado con id " + id));

        // Actualizar campos básicos
        apunteExistente.setTitulo(apunteActualizado.getTitulo());
        apunteExistente.setDescripcion(apunteActualizado.getDescripcion());
        apunteExistente.setFecha(apunteActualizado.getFecha());

        // Si también quieres actualizar el cliente
        if (apunteActualizado.getCliente() != null) {
            apunteExistente.setCliente(apunteActualizado.getCliente());
        }

        // Guardar cambios en BD
        return apunteClienteRepo.save(apunteExistente);
    }

}
