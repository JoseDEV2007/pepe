package com.mitocode.service.impl;

import com.mitocode.model.Cliente;
import com.mitocode.model.Padrillo;
import com.mitocode.repo.IPadrilloRepo;
import com.mitocode.service.IPadrilloService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PadrilloServiceImpl implements IPadrilloService {

    private final IPadrilloRepo padrilloRepo;

    public PadrilloServiceImpl(IPadrilloRepo padrilloRepo) {
        this.padrilloRepo = padrilloRepo;
    }


    // ============================================================
    // CREAR PADRILLO
    // ============================================================

    @Override
    public Padrillo crear(Padrillo padrillo) {
        return padrilloRepo.save(padrillo);
    }


    // ============================================================
    // CREAR PADRILLO PARA UN CLIENTE
    // ============================================================

    @Override
    public Padrillo crear(Padrillo padrillo, Long clienteId) {

        if (padrillo == null) {
            throw new RuntimeException("El padrillo no puede ser nulo.");
        }

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        // Crear referencia al cliente
        Cliente cliente = new Cliente();
        cliente.setId(clienteId);

        // Asociar el padrillo al cliente
        padrillo.setCliente(cliente);

        return padrilloRepo.save(padrillo);
    }


    // ============================================================
    // LISTAR TODOS
    // ============================================================

    @Override
    public List<Padrillo> listar() {
        return padrilloRepo.findAll();
    }


    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================

    @Override
    public List<Padrillo> listarPorCliente(Long clienteId) {

        if (clienteId == null || clienteId <= 0) {
            throw new RuntimeException("El cliente no es válido.");
        }

        return padrilloRepo.findByCliente_Id(clienteId);
    }


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @Override
    public Padrillo actualizar(Integer placa, Padrillo padrillo) {

        Padrillo existente = padrilloRepo.findById(placa)
                .orElseThrow(() ->
                        new RuntimeException("Padrillo no encontrado"));

        // Actualizamos los campos excepto la placa y cliente
        existente.setColor(padrillo.getColor());
        existente.setFechaNacimiento(
                padrillo.getFechaNacimiento()
        );
        existente.setFotoUrl(
                padrillo.getFotoUrl()
        );

        // NO cambiamos el cliente
        // El padrillo conserva su cliente original.

        return padrilloRepo.save(existente);
    }


    // ============================================================
    // ELIMINAR
    // ============================================================

    @Override
    public void eliminar(Integer placa) {

        if (!padrilloRepo.existsById(placa)) {
            throw new RuntimeException("Padrillo no encontrado");
        }

        padrilloRepo.deleteById(placa);
    }


    // ============================================================
    // ACTUALIZAR FOTO
    // ============================================================

    @Override
    public void actualizarFoto(Integer placa, String fotoUrl) {

        Padrillo existente = padrilloRepo.findById(placa)
                .orElseThrow(() ->
                        new RuntimeException("Padrillo no encontrado"));

        existente.setFotoUrl(fotoUrl);

        padrilloRepo.save(existente);
    }
}