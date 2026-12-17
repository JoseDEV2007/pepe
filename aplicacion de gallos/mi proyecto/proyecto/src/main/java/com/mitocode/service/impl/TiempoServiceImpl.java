package com.mitocode.service.impl;

import com.mitocode.model.Tiempo;
import com.mitocode.repo.ITiempoRepo;
import com.mitocode.service.ITiempoService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TiempoServiceImpl implements ITiempoService {

    private final ITiempoRepo repo;

    public TiempoServiceImpl(ITiempoRepo repo) {
        this.repo = repo;
    }

    @Override
    public Tiempo crear(Tiempo tiempo) {
        return repo.save(tiempo);
    }

    @Override
    public List<Tiempo> listar() {
        return repo.findAll();
    }

    @Override
    public Tiempo actualizar(Long id, Tiempo tiempo) {
        Optional<Tiempo> optional = repo.findById(id);
        if (optional.isPresent()) {
            tiempo.setId(id);
            return repo.save(tiempo);
        }
        return null; // o lanzar excepción personalizada
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Tiempo> listarPorEntrenamiento(Long entrenamientoId) {
        return repo.findByEntrenamientoId(entrenamientoId);
    }
}
