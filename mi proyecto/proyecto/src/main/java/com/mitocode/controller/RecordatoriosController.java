package com.mitocode.controller;

import com.mitocode.dto.RecordatoriosDTO;
import com.mitocode.service.IRecordatoriosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/recordatorios")
public class RecordatoriosController {

    @Autowired
    private IRecordatoriosService recordatoriosService;


    // ============================================================
    // OBTENER RECORDATORIOS
    // ============================================================

    @GetMapping("/{clienteId}")
    public ResponseEntity<RecordatoriosDTO> getRecordatorios(
            @PathVariable Long clienteId) {

        RecordatoriosDTO recordatorios =
                recordatoriosService.getRecordatoriosByCliente(clienteId);

        return ResponseEntity.ok(recordatorios);
    }


    // ============================================================
    // GUARDAR / ACTUALIZAR
    // ============================================================

    @PostMapping("/{clienteId}")
    public ResponseEntity<RecordatoriosDTO> saveOrUpdateRecordatorios(
            @PathVariable Long clienteId,
            @RequestBody RecordatoriosDTO recordatorios) {

        RecordatoriosDTO saved =
                recordatoriosService.saveOrUpdateRecordatorios(
                        clienteId,
                        recordatorios
                );

        return ResponseEntity.ok(saved);
    }


    // ============================================================
    // CALCULAR LIMPIEZA
    // ============================================================

    @GetMapping("/{clienteId}/limpieza")
    public ResponseEntity<List<LocalDate>> calcularFechasLimpieza(
            @PathVariable Long clienteId,
            @RequestParam(defaultValue = "5") int cantidad) {

        List<LocalDate> fechas =
                recordatoriosService.calcularFechasLimpieza(
                        clienteId,
                        cantidad
                );

        return ResponseEntity.ok(fechas);
    }


    // ============================================================
    // CALCULAR DESPARASITACIÓN
    // ============================================================

    @GetMapping("/{clienteId}/desparasitacion")
    public ResponseEntity<List<LocalDate>> calcularFechasDesparasitacion(
            @PathVariable Long clienteId,
            @RequestParam(defaultValue = "5") int cantidad) {

        List<LocalDate> fechas =
                recordatoriosService.calcularFechasDesparasitacion(
                        clienteId,
                        cantidad
                );

        return ResponseEntity.ok(fechas);
    }
}