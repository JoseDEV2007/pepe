package com.mitocode.service;

import com.mitocode.model.Pollos;

import java.util.List;

public interface IPollosService {

    Pollos crear(Pollos pollo);

    List<Pollos> listar();

    Pollos actualizar(String placa, Pollos pollo);

    void eliminar(String placa);

    // Listar los pollos de una camada
    List<Pollos> listarPorCamada(Integer idCamada);
}