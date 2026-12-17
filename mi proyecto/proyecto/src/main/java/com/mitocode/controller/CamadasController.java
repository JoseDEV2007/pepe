package com.mitocode.controller;

import com.mitocode.model.Camadas;
import com.mitocode.service.ICamadasService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/camadas")
public class CamadasController {

    private final ICamadasService service;

    public CamadasController(ICamadasService service) {
        this.service = service;
    }

    // ============================================================
    // CREAR CAMADA PARA UN CLIENTE
    // ============================================================

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<?> crear(
            @PathVariable Long clienteId,
            @RequestBody Camadas camada) {

        try {

            Camadas nueva = service.crear(camada, clienteId);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(nueva);

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al crear la camada: " + e.getMessage());
        }
    }


    // ============================================================
    // LISTAR TODAS LAS CAMADAS
    // ============================================================

    @GetMapping
    public ResponseEntity<List<Camadas>> listar() {

        return ResponseEntity.ok(service.listar());
    }


    // ============================================================
    // LISTAR CAMADAS DE UN CLIENTE
    // ============================================================

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Camadas>> listarPorCliente(
            @PathVariable Long clienteId) {

        return ResponseEntity.ok(
                service.listarPorCliente(clienteId)
        );
    }


    // ============================================================
    // OBTENER UNA CAMADA POR ID
    // ============================================================

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(
            @PathVariable Integer id) {

        try {

            Camadas camada = service.obtener(id);

            if (camada == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(camada);

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al obtener la camada: " + e.getMessage());
        }
    }


    // ============================================================
    // ACTUALIZAR CAMADA
    // ============================================================

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Integer id,
            @RequestBody Camadas camada) {

        try {

            Camadas actualizada = service.actualizar(id, camada);

            return ResponseEntity.ok(actualizada);

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al actualizar la camada: " + e.getMessage());
        }
    }


    // ============================================================
    // ELIMINAR CAMADA
    // ============================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Integer id) {

        try {

            service.eliminar(id);

            return ResponseEntity.ok(
                    "Camada eliminada correctamente."
            );

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("Error al eliminar la camada: " + e.getMessage());
        }
    }
}