package com.mitocode.service.impl;

import com.mitocode.model.Cliente;
import com.mitocode.model.Madrilla;
import com.mitocode.repo.IMadrillaRepo;
import com.mitocode.service.IMadrillaService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MadrillaServiceImpl implements IMadrillaService {

    private final IMadrillaRepo madrillaRepo;

    public MadrillaServiceImpl(IMadrillaRepo madrillaRepo) {
        this.madrillaRepo = madrillaRepo;
    }

    // ============================================================
    // CREAR NORMAL
    // ============================================================

    @Override
    public Madrilla crear(Madrilla madrilla) {
        return madrillaRepo.save(madrilla);
    }


    // ============================================================
    // CREAR PARA UN CLIENTE
    // ============================================================

    @Override
    public Madrilla crear(Madrilla madrilla, Long clienteId) {

        if (madrilla == null) {
            throw new RuntimeException("La madrilla no puede ser nula.");
        }

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        // Crear referencia al cliente
        Cliente cliente = new Cliente();
        cliente.setId(clienteId);

        // Asignar cliente a la madrilla
        madrilla.setCliente(cliente);

        return madrillaRepo.save(madrilla);
    }


    // ============================================================
    // LISTAR TODAS
    // ============================================================

    @Override
    public List<Madrilla> listar() {
        return madrillaRepo.findAll();
    }


    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================

    @Override
    public List<Madrilla> listarPorCliente(Long clienteId) {

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        return madrillaRepo.findByCliente_Id(clienteId);
    }


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @Override
    public Madrilla actualizar(Integer placa, Madrilla madrilla) {

        Madrilla existente = madrillaRepo.findById(placa)
                .orElseThrow(() ->
                        new RuntimeException("Madrilla no encontrada"));

        // Actualizamos los campos excepto la placa (ID)
        existente.setColor(madrilla.getColor());
        existente.setFechaNacimiento(madrilla.getFechaNacimiento());
        existente.setFotoUrl(madrilla.getFotoUrl());

        // NO cambiamos el cliente
        // La madrilla conserva su cliente original.

        return madrillaRepo.save(existente);
    }


    // ============================================================
    // ELIMINAR
    // ============================================================

    @Override
    public void eliminar(Integer placa) {

        if (!madrillaRepo.existsById(placa)) {
            throw new RuntimeException("Madrilla no encontrada");
        }

        madrillaRepo.deleteById(placa);
    }


    // ============================================================
    // ACTUALIZAR FOTO
    // ============================================================

    @Override
    public void actualizarFoto(Integer placa, String fotoUrl) {

        Madrilla existente = madrillaRepo.findById(placa)
                .orElseThrow(() ->
                        new RuntimeException("Madrilla no encontrada"));

        existente.setFotoUrl(fotoUrl);

        madrillaRepo.save(existente);
    }
}