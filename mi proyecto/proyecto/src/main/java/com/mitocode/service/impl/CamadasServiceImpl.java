package com.mitocode.service.impl;

import com.mitocode.model.Camadas;
import com.mitocode.model.Cliente;
import com.mitocode.model.Pollos;
import com.mitocode.repo.ICamadasRepo;
import com.mitocode.service.ICamadasService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CamadasServiceImpl implements ICamadasService {

    private final ICamadasRepo repo;

    public CamadasServiceImpl(ICamadasRepo repo) {
        this.repo = repo;
    }

    // ============================================================
    // CREAR CAMADA PARA UN CLIENTE
    // ============================================================

    @Override
    public Camadas crear(Camadas camada, Long clienteId) {

        if (camada == null) {
            throw new RuntimeException("La camada no puede ser nula.");
        }

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        if (camada.getMadrilla() == null) {
            throw new RuntimeException("Debe seleccionar una madrilla.");
        }

        if (camada.getPadrillo() == null) {
            throw new RuntimeException("Debe seleccionar un padrillo.");
        }

        // ========================================================
        // CREAR REFERENCIA AL CLIENTE
        // ========================================================

        Cliente cliente = new Cliente();
        cliente.setId(clienteId);

        // Cliente de la camada
        camada.setCliente(cliente);

        // ========================================================
        // ASIGNAR CAMADA Y CLIENTE A LOS POLLOS
        // ========================================================

        if (camada.getPollos() != null) {

            for (Pollos pollo : camada.getPollos()) {

                // El pollo pertenece a esta camada
                pollo.setCamada(camada);

                // El pollo pertenece al mismo cliente
                pollo.setCliente(cliente);
            }
        }

        // ========================================================
        // GUARDAR
        // ========================================================

        return repo.save(camada);
    }


    // ============================================================
    // LISTAR TODAS
    // ============================================================

    @Override
    public List<Camadas> listar() {

        return repo.findAll();
    }


    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================

    @Override
    public List<Camadas> listarPorCliente(Long clienteId) {

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        return repo.findByCliente_Id(clienteId);
    }


    // ============================================================
    // OBTENER POR ID
    // ============================================================

    @Override
    public Camadas obtener(Integer id) {

        return repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Camada no encontrada."));
    }


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @Override
    public Camadas actualizar(Integer id, Camadas camada) {

        Camadas existente = repo.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Camada no encontrada."));

        existente.setFechaNacimiento(
                camada.getFechaNacimiento()
        );

        existente.setNombreLote(
                camada.getNombreLote()
        );

        existente.setMadrilla(
                camada.getMadrilla()
        );

        existente.setPadrillo(
                camada.getPadrillo()
        );

        // ========================================================
        // OBTENER EL CLIENTE ORIGINAL
        // ========================================================

        Cliente cliente = existente.getCliente();

        // ========================================================
        // ACTUALIZAR POLLOS
        // ========================================================

        existente.getPollos().clear();

        if (camada.getPollos() != null) {

            for (Pollos pollo : camada.getPollos()) {

                // Camada del pollo
                pollo.setCamada(existente);

                // Cliente del pollo
                pollo.setCliente(cliente);

                existente.getPollos().add(pollo);
            }
        }

        return repo.save(existente);
    }


    // ============================================================
    // ELIMINAR
    // ============================================================

    @Override
    public void eliminar(Integer id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("La camada no existe.");
        }

        repo.deleteById(id);
    }
}