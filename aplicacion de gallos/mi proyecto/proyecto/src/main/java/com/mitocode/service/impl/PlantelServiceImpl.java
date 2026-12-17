
        package com.mitocode.service.impl;

import com.mitocode.model.Cliente;
import com.mitocode.model.Plantel;
import com.mitocode.repo.IClienteRepo;
import com.mitocode.repo.IPlantelRepo;
import com.mitocode.service.IPlantelService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PlantelServiceImpl implements IPlantelService {

    private final IPlantelRepo plantelRepo;
    private final IClienteRepo clienteRepo;

    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public PlantelServiceImpl(
            IPlantelRepo plantelRepo,
            IClienteRepo clienteRepo) {

        this.plantelRepo = plantelRepo;
        this.clienteRepo = clienteRepo;
    }

    // ============================================================
    // OBTENER ESTADO
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public Plantel obtenerEstado(
            Long clienteId,
            String claveEstado) {

        if (clienteId == null || clienteId <= 0) {
            return null;
        }

        if (claveEstado == null ||
                claveEstado.trim().isEmpty()) {
            return null;
        }

        String clave = claveEstado.trim();

        return plantelRepo
                .findByCliente_IdAndClaveEstado(
                        clienteId,
                        clave
                )
                .orElse(null);
    }

    // ============================================================
    // LISTAR ESTADOS DEL CLIENTE
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public List<Plantel> listarEstados(Long clienteId) {

        if (clienteId == null || clienteId <= 0) {
            return List.of();
        }

        List<Plantel> estados = plantelRepo.findByCliente_Id(clienteId);

        // Fuerza la carga del cliente antes de que Jackson
        // intente convertir la respuesta a JSON.
        estados.forEach(plantel -> {
            if (plantel.getCliente() != null) {
                plantel.getCliente().getId();
            }
        });

        return estados;
    }

    // ============================================================
    // GUARDAR / ACTUALIZAR ESTADO
    //
    // true  = ACTIVO
    // false = INACTIVO
    //
    // Si ya existe:
    //     actualiza el mismo registro.
    //
    // Si no existe:
    //     crea uno nuevo.
    //
    // Esto permite:
    //     ACTIVO -> INACTIVO
    //     INACTIVO -> ACTIVO
    // ============================================================

    @Override
    @Transactional
    public Plantel guardarEstado(
            Long clienteId,
            String claveEstado,
            boolean activo) {

        // --------------------------------------------------------
        // VALIDAR CLIENTE
        // --------------------------------------------------------

        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException(
                    "El cliente es inválido."
            );
        }

        // --------------------------------------------------------
        // VALIDAR CLAVE
        // --------------------------------------------------------

        if (claveEstado == null ||
                claveEstado.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "La clave del estado es obligatoria."
            );
        }

        String clave = claveEstado.trim();

        // --------------------------------------------------------
        // BUSCAR CLIENTE
        // --------------------------------------------------------

        Cliente cliente = clienteRepo
                .findById(clienteId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cliente no encontrado."
                        )
                );

        // --------------------------------------------------------
        // BUSCAR ESTADO EXISTENTE
        // --------------------------------------------------------

        Plantel plantel = plantelRepo
                .findByCliente_IdAndClaveEstado(
                        clienteId,
                        clave
                )
                .orElse(null);

        // --------------------------------------------------------
        // SI NO EXISTE -> CREAR
        // --------------------------------------------------------

        if (plantel == null) {

            plantel = new Plantel();

            plantel.setCliente(cliente);

            plantel.setClaveEstado(clave);
        }

        // --------------------------------------------------------
        // ACTUALIZAR ESTADO
        //
        // AQUÍ ESTÁ LO IMPORTANTE:
        //
        // activo = false -> guarda INACTIVO
        // activo = true  -> guarda ACTIVO
        // --------------------------------------------------------

        plantel.setActivo(activo);

        // --------------------------------------------------------
        // GUARDAR EN BD
        // --------------------------------------------------------

        Plantel guardado = plantelRepo.save(plantel);

        System.out.println(
                "PLANTEL GUARDADO | Cliente: " +
                        clienteId +
                        " | Clave: " +
                        clave +
                        " | Activo: " +
                        activo
        );

        return guardado;
    }
}
