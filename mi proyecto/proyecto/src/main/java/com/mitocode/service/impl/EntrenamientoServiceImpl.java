package com.mitocode.service.impl;

import com.mitocode.dto.EntrenamientoDTO;
import com.mitocode.dto.TiempoDto;
import com.mitocode.model.Cliente;
import com.mitocode.model.Entrenamiento;
import com.mitocode.model.Tiempo;
import com.mitocode.repo.IClienteRepo;
import com.mitocode.repo.IEntrenamientoRepo;
import com.mitocode.service.IEntrenamientoService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class EntrenamientoServiceImpl implements IEntrenamientoService {

    private final IEntrenamientoRepo repo;
    private final IClienteRepo clienteRepo;

    public EntrenamientoServiceImpl(
            IEntrenamientoRepo repo,
            IClienteRepo clienteRepo) {

        this.repo = repo;
        this.clienteRepo = clienteRepo;
    }

    // ============================================================
    // CREAR
    // ============================================================

    @Override
    public Entrenamiento crear(EntrenamientoDTO dto) {

        if (dto == null) {
            throw new RuntimeException(
                    "El entrenamiento no puede ser nulo."
            );
        }

        if (dto.getClienteId() == null || dto.getClienteId() <= 0) {
            throw new RuntimeException(
                    "El clienteId es inválido."
            );
        }

        Cliente cliente = clienteRepo.findById(dto.getClienteId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Cliente no encontrado con id: "
                                        + dto.getClienteId()
                        )
                );

        Entrenamiento entrenamiento = new Entrenamiento();

        entrenamiento.setPlaca(dto.getPlaca());
        entrenamiento.setColor(dto.getColor());
        entrenamiento.setObservaciones(dto.getObservaciones());
        entrenamiento.setResultado(dto.getResultado());

        // ========================================================
        // FECHA
        // ========================================================

        if (dto.getFecha() != null) {
            entrenamiento.setFecha(dto.getFecha());
        } else {
            entrenamiento.setFecha(LocalDate.now());
        }

        entrenamiento.setSexo(dto.getSexo());
        entrenamiento.setEdadMeses(dto.getEdadMeses());

        // ========================================================
        // CLIENTE
        // ========================================================

        entrenamiento.setCliente(cliente);

        // ========================================================
        // CAMADA
        // ========================================================

        // Por ahora la camada es opcional
        entrenamiento.setCamada(null);

        // ========================================================
        // TIEMPOS
        // ========================================================

        List<Tiempo> tiempos = new ArrayList<>();

        if (dto.getTiempos() != null) {

            for (TiempoDto t : dto.getTiempos()) {

                if (t == null) {
                    continue;
                }

                Tiempo tiempo = new Tiempo();

                tiempo.setValor(t.getValor());
                tiempo.setEtiqueta(t.getEtiqueta());

                tiempo.setEntrenamiento(entrenamiento);

                tiempos.add(tiempo);
            }
        }

        entrenamiento.setTiempos(tiempos);

        // ========================================================
        // LOG
        // ========================================================

        System.out.println(
                ">>> Guardando entrenamiento"
                        + " clienteId=" + dto.getClienteId()
                        + ", placa=" + dto.getPlaca()
                        + ", color=" + dto.getColor()
        );

        return repo.save(entrenamiento);
    }

    // ============================================================
    // LISTAR TODOS
    // ============================================================

    @Override
    public List<Entrenamiento> listar() {
        return repo.findAll();
    }

    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public List<Entrenamiento> listarPorCliente(Long clienteId) {

        if (clienteId == null || clienteId <= 0) {

            throw new RuntimeException(
                    "El cliente no es válido."
            );
        }

        System.out.println(
                ">>> Buscando entrenamientos del clienteId="
                        + clienteId
        );

        List<Entrenamiento> entrenamientos =
                repo.findByCliente_Id(clienteId);

        System.out.println(
                ">>> Entrenamientos encontrados="
                        + entrenamientos.size()
        );

        return entrenamientos;
    }

    // ============================================================
    // OBTENER POR ID
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public Entrenamiento obtener(Long id) {

        if (id == null || id <= 0) {

            throw new RuntimeException(
                    "El id del entrenamiento no es válido."
            );
        }

        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Entrenamiento no encontrado."
                        )
                );
    }

    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @Override
    public Entrenamiento actualizar(
            Long id,
            EntrenamientoDTO dto) {

        if (dto == null) {

            throw new RuntimeException(
                    "El entrenamiento no puede ser nulo."
            );
        }

        Entrenamiento existente = obtener(id);

        existente.setPlaca(dto.getPlaca());
        existente.setColor(dto.getColor());
        existente.setObservaciones(dto.getObservaciones());
        existente.setResultado(dto.getResultado());

        // ========================================================
        // FECHA
        // ========================================================

        if (dto.getFecha() != null) {

            existente.setFecha(dto.getFecha());

        } else {

            existente.setFecha(LocalDate.now());
        }

        existente.setSexo(dto.getSexo());
        existente.setEdadMeses(dto.getEdadMeses());

        // ========================================================
        // TIEMPOS
        // ========================================================

        existente.getTiempos().clear();

        if (dto.getTiempos() != null) {

            for (TiempoDto t : dto.getTiempos()) {

                if (t == null) {
                    continue;
                }

                Tiempo tiempo = new Tiempo();

                tiempo.setValor(t.getValor());
                tiempo.setEtiqueta(t.getEtiqueta());

                tiempo.setEntrenamiento(existente);

                existente.getTiempos().add(tiempo);
            }
        }

        System.out.println(
                ">>> Actualizando entrenamiento"
                        + " ID=" + id
                        + ", placa=" + dto.getPlaca()
                        + ", color=" + dto.getColor()
        );

        return repo.save(existente);
    }

    // ============================================================
    // ELIMINAR
    // ============================================================

    @Override
    public void eliminar(Long id) {

        if (id == null || id <= 0) {

            throw new RuntimeException(
                    "El id del entrenamiento no es válido."
            );
        }

        if (!repo.existsById(id)) {

            throw new RuntimeException(
                    "El entrenamiento no existe."
            );
        }

        repo.deleteById(id);

        System.out.println(
                ">>> Entrenamiento eliminado ID=" + id
        );
    }

    // ============================================================
    // BUSCAR POR PLACA
    // ============================================================

    @Override
    @Transactional(readOnly = true)
    public Entrenamiento buscarPorPlaca(String placa) {

        if (placa == null || placa.isBlank()) {
            return null;
        }

        return repo.findByPlaca(placa)
                .stream()
                .findFirst()
                .orElse(null);
    }
}