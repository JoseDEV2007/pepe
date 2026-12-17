package com.mitocode.service;

import com.mitocode.model.Tiempo;
import java.util.List;

public interface ITiempoService {
    Tiempo crear(Tiempo tiempo);
    List<Tiempo> listar();
    Tiempo actualizar(Long id, Tiempo tiempo);
    void eliminar(Long id);
    List<Tiempo> listarPorEntrenamiento(Long entrenamientoId);
}
