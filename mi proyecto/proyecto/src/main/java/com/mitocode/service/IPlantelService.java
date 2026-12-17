
        package com.mitocode.service;

import com.mitocode.model.Plantel;

import java.util.List;

public interface IPlantelService {

    // ============================================================
    // OBTENER ESTADO DE UN ANIMAL
    // ============================================================

    Plantel obtenerEstado(
            Long clienteId,
            String claveEstado
    );

    // ============================================================
    // LISTAR ESTADOS DEL CLIENTE
    // ============================================================

    List<Plantel> listarEstados(
            Long clienteId
    );

    // ============================================================
    // GUARDAR / ACTUALIZAR ESTADO
    //
    // activo = true  -> ACTIVO
    // activo = false -> INACTIVO
    // ============================================================

    Plantel guardarEstado(
            Long clienteId,
            String claveEstado,
            boolean activo
    );
}
