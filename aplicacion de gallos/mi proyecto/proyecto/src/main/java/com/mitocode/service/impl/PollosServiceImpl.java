package com.mitocode.service.impl;

import com.mitocode.model.Pollos;
import com.mitocode.repo.IPollosRepo;
import com.mitocode.service.IPollosService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollosServiceImpl implements IPollosService {

    private final IPollosRepo repo;

    public PollosServiceImpl(IPollosRepo repo) {
        this.repo = repo;
    }

    @Override
    public Pollos crear(Pollos pollo) {
        return repo.save(pollo);
    }

    @Override
    public List<Pollos> listar() {
        return repo.findAll();
    }

    @Override
    public Pollos actualizar(String placa, Pollos pollo) {
        pollo.setPlaca(placa); // 🔹 usamos placa como identificador
        return repo.save(pollo);
    }

    @Override
    public void eliminar(String placa) {
        repo.deleteById(placa); // 🔹 eliminamos por placa
    }

    @Override
    public List<Pollos> listarPorCamada(Integer idCamada) {
        return repo.findByCamada_IdCamada(idCamada);
    }
}
