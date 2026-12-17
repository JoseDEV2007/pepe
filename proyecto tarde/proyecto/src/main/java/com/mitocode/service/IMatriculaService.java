package com.mitocode.service;

import com.mitocode.model.Matricula;
import java.util.List;
import java.util.Map;

public interface IMatriculaService {
    Matricula registrar(Matricula matricula);
    Map<String, List<String>> obtenerCursosConEstudiantes();
}
