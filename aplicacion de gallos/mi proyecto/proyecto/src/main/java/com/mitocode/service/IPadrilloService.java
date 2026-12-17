package com.mitocode.service;

import com.mitocode.model.Padrillo;

import java.util.List;

public interface IPadrilloService {

    // ============================================================
    // CREAR
    // ============================================================

    Padrillo crear(Padrillo padrillo);

    // Crear para un cliente específico
    Padrillo crear(Padrillo padrillo, Long clienteId);


    // ============================================================
    // LISTAR
    // ============================================================

    List<Padrillo> listar();

    // Listar solamente los padrillos de un cliente
    List<Padrillo> listarPorCliente(Long clienteId);


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    Padrillo actualizar(Integer placa, Padrillo padrillo);


    // ============================================================
    // ELIMINAR
    // ============================================================

    void eliminar(Integer placa);


    // ============================================================
    // FOTO
    // ============================================================

    void actualizarFoto(Integer placa, String fotoUrl);
}