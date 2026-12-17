package com.mitocode.service;

import com.mitocode.model.Estudiante;

import java.util.List;

public interface IEstudianteService {
    Estudiante crear(Estudiante estudiante);
    List<Estudiante> listar();
    Estudiante buscarPorId(Integer id);
    void eliminar(Integer id);
    Estudiante actualizar(Integer id, Estudiante estudiante);

}

