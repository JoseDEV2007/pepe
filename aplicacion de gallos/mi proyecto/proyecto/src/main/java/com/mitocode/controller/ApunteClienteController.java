package com.mitocode.controller;

import com.mitocode.model.ApunteCliente;
import com.mitocode.model.Cliente;
import com.mitocode.service.IApunteClienteService;
import com.mitocode.repo.IClienteRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apuntes")
public class ApunteClienteController {

    @Autowired
    private IApunteClienteService apunteClienteService;

    @Autowired
    private IClienteRepo clienteRepo;

    // 🔹 Listar apuntes de un cliente
    @GetMapping("/{clienteId}")
    public ResponseEntity<List<ApunteCliente>> listarApuntesPorCliente(@PathVariable Long clienteId) {
        List<ApunteCliente> apuntes = apunteClienteService.listarApuntesPorCliente(clienteId);
        return ResponseEntity.ok(apuntes);
    }

    // 🔹 Guardar un nuevo apunte
    @PostMapping
    public ResponseEntity<ApunteCliente> guardarApunte(@RequestBody ApunteCliente apunte) {
        // Buscar el cliente completo por su ID
        Cliente cliente = clienteRepo.findById(apunte.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        // Asignar el cliente completo al apunte
        apunte.setCliente(cliente);

        // Guardar el apunte
        ApunteCliente nuevo = apunteClienteService.guardarApunte(apunte);

        // Devolver el apunte con el cliente completo
        return ResponseEntity.ok(nuevo);
    }

    // 🔹 Obtener un apunte por ID
    @GetMapping("/detalle/{id}")
    public ResponseEntity<ApunteCliente> obtenerApuntePorId(@PathVariable Long id) {
        ApunteCliente apunte = apunteClienteService.obtenerApuntePorId(id);
        return ResponseEntity.ok(apunte);
    }

    // 🔹 Eliminar un apunte por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarApunte(@PathVariable Long id) {
        apunteClienteService.eliminarApunte(id);
        return ResponseEntity.noContent().build();
    }
    // 🔹 Editar un apunte existente
    @PutMapping("/{id}")
    public ResponseEntity<ApunteCliente> actualizarApunte(
            @PathVariable Long id,
            @RequestBody ApunteCliente apunteActualizado) {

        // Buscar el apunte existente
        ApunteCliente apunteExistente = apunteClienteService.obtenerApuntePorId(id);
        if (apunteExistente == null) {
            return ResponseEntity.notFound().build();
        }

        // Actualizar campos básicos
        apunteExistente.setTitulo(apunteActualizado.getTitulo());
        apunteExistente.setDescripcion(apunteActualizado.getDescripcion());
        apunteExistente.setFecha(apunteActualizado.getFecha());

        // Si también quieres actualizar el cliente
        if (apunteActualizado.getCliente() != null) {
            Cliente cliente = clienteRepo.findById(apunteActualizado.getCliente().getId())
                    .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
            apunteExistente.setCliente(cliente);
        }

        // Guardar cambios
        ApunteCliente actualizado = apunteClienteService.guardarApunte(apunteExistente);

        return ResponseEntity.ok(actualizado);
    }

}
