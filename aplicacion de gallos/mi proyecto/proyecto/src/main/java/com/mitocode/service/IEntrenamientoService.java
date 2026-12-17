package com.mitocode.service;

import com.mitocode.dto.EntrenamientoDTO;
import com.mitocode.model.Entrenamiento;

import java.util.List;

public interface IEntrenamientoService {

    // ============================================================
    // CREAR ENTRENAMIENTO
    // ============================================================
    // El clienteId viene dentro del DTO.
    // La camada puede ser NULL.
    Entrenamiento crear(EntrenamientoDTO dto);


    // ============================================================
    // LISTAR TODOS
    // ============================================================
    List<Entrenamiento> listar();


    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================
    List<Entrenamiento> listarPorCliente(Long clienteId);


    // ============================================================
    // OBTENER POR ID
    // ============================================================
    Entrenamiento obtener(Long id);


    // ============================================================
    // ACTUALIZAR
    // ============================================================
    Entrenamiento actualizar(
            Long id,
            EntrenamientoDTO dto
    );


    // ============================================================
    // ELIMINAR
    // ============================================================
    void eliminar(Long id);


    // ============================================================
    // BUSCAR POR PLACA
    // ============================================================
    Entrenamiento buscarPorPlaca(String placa);
}