package com.mitocode.service;

import com.mitocode.model.Camadas;

import java.util.List;

public interface ICamadasService {

    // Crear camada para un cliente
    Camadas crear(Camadas camada, Long clienteId);

    // Listar todas
    List<Camadas> listar();

    // Listar camadas de un cliente
    List<Camadas> listarPorCliente(Long clienteId);

    // Obtener una camada por ID
    Camadas obtener(Integer id);

    // Actualizar
    Camadas actualizar(Integer id, Camadas camada);

    // Eliminar
    void eliminar(Integer id);
}