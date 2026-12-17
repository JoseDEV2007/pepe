package com.mitocode.service;

import com.mitocode.model.Madrilla;

import java.util.List;

public interface IMadrillaService {

    // 🔹 Crear normal
    Madrilla crear(Madrilla madrilla);

    // 🔹 Crear para un cliente
    Madrilla crear(Madrilla madrilla, Long clienteId);

    // 🔹 Listar todas
    List<Madrilla> listar();

    // 🔹 Listar solamente las del cliente
    List<Madrilla> listarPorCliente(Long clienteId);

    // 🔹 Actualizar
    Madrilla actualizar(Integer placa, Madrilla madrilla);

    // 🔹 Eliminar
    void eliminar(Integer placa);

    // 🔹 Actualizar foto
    void actualizarFoto(Integer placa, String fotoUrl);
}