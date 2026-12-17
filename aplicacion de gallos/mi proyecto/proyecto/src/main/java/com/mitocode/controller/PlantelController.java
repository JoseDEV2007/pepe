
        package com.mitocode.controller;

import com.mitocode.model.Plantel;
import com.mitocode.service.IPlantelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plantel")
@CrossOrigin(
        origins = {
                "http://localhost:5197",
                "http://127.0.0.1:5197",
                "http://192.168.101.25:5197"
        },
        allowedHeaders = "*",
        methods = {
                RequestMethod.GET,
                RequestMethod.POST,
                RequestMethod.PUT,
                RequestMethod.DELETE,
                RequestMethod.OPTIONS
        }
)
public class PlantelController {

    private final IPlantelService plantelService;

    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public PlantelController(
            IPlantelService plantelService) {

        this.plantelService = plantelService;
    }

    // ============================================================
    // LISTAR ESTADOS DEL CLIENTE
    // ============================================================

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Plantel>> listarEstados(
            @PathVariable Long clienteId) {

        return ResponseEntity.ok(
                plantelService.listarEstados(clienteId)
        );
    }

    // ============================================================
    // OBTENER ESTADO DE UN ANIMAL
    // ============================================================

    @GetMapping("/cliente/{clienteId}/estado")
    public ResponseEntity<Plantel> obtenerEstado(
            @PathVariable Long clienteId,
            @RequestParam String claveEstado) {

        Plantel estado =
                plantelService.obtenerEstado(
                        clienteId,
                        claveEstado
                );

        if (estado == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(estado);
    }

    // ============================================================
    // GUARDAR / ACTUALIZAR ESTADO
    // ============================================================

    @PutMapping("/estado")
    public ResponseEntity<Plantel> guardarEstado(
            @RequestBody PlantelEstadoRequest request) {

        Plantel estado =
                plantelService.guardarEstado(
                        request.getClienteId(),
                        request.getClaveEstado(),
                        request.isActivo()
                );

        return ResponseEntity.ok(estado);
    }

    // ============================================================
    // DTO PARA ACTUALIZAR ESTADO
    // ============================================================

    public static class PlantelEstadoRequest {

        private Long clienteId;

        private String claveEstado;

        private boolean activo;

        public PlantelEstadoRequest() {
        }

        public Long getClienteId() {
            return clienteId;
        }

        public void setClienteId(Long clienteId) {
            this.clienteId = clienteId;
        }

        public String getClaveEstado() {
            return claveEstado;
        }

        public void setClaveEstado(String claveEstado) {
            this.claveEstado = claveEstado;
        }

        public boolean isActivo() {
            return activo;
        }

        public void setActivo(boolean activo) {
            this.activo = activo;
        }
    }
}
