package com.mitocode.service.impl;

import com.mitocode.model.Curso;
import com.mitocode.repo.ICursoRepo;
import com.mitocode.service.ICursoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoServiceImpl implements ICursoService {

    private final ICursoRepo cursoRepo;

    public CursoServiceImpl(ICursoRepo cursoRepo) {
        this.cursoRepo = cursoRepo;
    }

    @Override
    public Curso crear(Curso curso) {
        return cursoRepo.save(curso);
    }

    @Override
    public List<Curso> listar() {
        return cursoRepo.findAll();
    }

    @Override
    public Curso actualizar(Integer id, Curso curso) {
        Curso existente = cursoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        // Actualizamos los campos necesarios
        existente.setNombre(curso.getNombre());
        existente.setSiglas(curso.getSiglas());
        existente.setEstado(curso.getEstado());

        return cursoRepo.save(existente);
    }

    @Override
    public void eliminar(Integer id) {
        if (!cursoRepo.existsById(id)) {
            throw new RuntimeException("Curso no encontrado");
        }
        cursoRepo.deleteById(id);
    }
}
