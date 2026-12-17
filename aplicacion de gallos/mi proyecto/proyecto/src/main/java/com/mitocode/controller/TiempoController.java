package com.mitocode.controller;

import com.mitocode.model.Tiempo;
import com.mitocode.service.ITiempoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tiempos")
public class TiempoController {

    private final ITiempoService service;

    public TiempoController(ITiempoService service) {
        this.service = service;
    }

    // Listar todos los tiempos
    @GetMapping
    public List<Tiempo> listar() {
        return service.listar();
    }

    // Listar tiempos por entrenamiento
    @GetMapping("/entrenamiento/{entrenamientoId}")
    public List<Tiempo> listarPorEntrenamiento(@PathVariable Long entrenamientoId) {
        return service.listarPorEntrenamiento(entrenamientoId);
    }

    // Crear un tiempo
    @PostMapping
    public ResponseEntity<Tiempo> crear(@RequestBody Tiempo tiempo) {
        Tiempo nuevo = service.crear(tiempo);
        return ResponseEntity.ok(nuevo);
    }

    // Actualizar un tiempo por ID
    @PutMapping("/{id}")
    public ResponseEntity<Tiempo> actualizar(@PathVariable Long id, @RequestBody Tiempo tiempo) {
        Tiempo actualizado = service.actualizar(id, tiempo);
        return actualizado != null ? ResponseEntity.ok(actualizado) : ResponseEntity.notFound().build();
    }

    // Eliminar un tiempo por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
