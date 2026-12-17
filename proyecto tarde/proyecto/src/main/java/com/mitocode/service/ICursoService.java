package com.mitocode.service;

import com.mitocode.model.Curso;
import java.util.List;

public interface ICursoService {
    Curso crear(Curso curso);
    List<Curso> listar();
    Curso actualizar(Integer id, Curso curso);
    void eliminar(Integer id);
}
