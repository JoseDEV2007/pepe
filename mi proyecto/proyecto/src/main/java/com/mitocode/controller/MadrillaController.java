package com.mitocode.controller;

import com.mitocode.model.Madrilla;
import com.mitocode.service.IMadrillaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/madrillas")
//@CrossOrigin(origins = "http://localhost:5197")
public class MadrillaController {

    private final IMadrillaService madrillaService;

    public MadrillaController(IMadrillaService madrillaService) {
        this.madrillaService = madrillaService;
    }


    // ============================================================
    // CREAR MADRILLA
    // ============================================================

    @PostMapping
    public ResponseEntity<Madrilla> crear(
            @Valid @RequestBody Madrilla madrilla) {

        return ResponseEntity.ok(
                madrillaService.crear(madrilla)
        );
    }


    // ============================================================
    // CREAR MADRILLA PARA UN CLIENTE
    // ============================================================

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<Madrilla> crearParaCliente(
            @PathVariable Long clienteId,
            @Valid @RequestBody Madrilla madrilla) {

        return ResponseEntity.ok(
                madrillaService.crear(madrilla, clienteId)
        );
    }


    // ============================================================
    // LISTAR TODAS
    // ============================================================

    @GetMapping
    public ResponseEntity<List<Madrilla>> listar() {

        return ResponseEntity.ok(
                madrillaService.listar()
        );
    }


    // ============================================================
    // LISTAR MADRILLAS DEL CLIENTE
    // ============================================================

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Madrilla>> listarPorCliente(
            @PathVariable Long clienteId) {

        return ResponseEntity.ok(
                madrillaService.listarPorCliente(clienteId)
        );
    }


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @PutMapping("/{placa}")
    public ResponseEntity<Madrilla> actualizar(
            @PathVariable Integer placa,
            @Valid @RequestBody Madrilla madrilla) {

        return ResponseEntity.ok(
                madrillaService.actualizar(placa, madrilla)
        );
    }


    // ============================================================
    // ELIMINAR
    // ============================================================

    @DeleteMapping("/{placa}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Integer placa) {

        madrillaService.eliminar(placa);

        return ResponseEntity.noContent().build();
    }


    // ============================================================
    // SUBIR FOTO
    // ============================================================

    @PostMapping("/{placa}/foto")
    public ResponseEntity<String> subirFoto(
            @PathVariable Integer placa,
            @RequestParam("file") MultipartFile file) {

        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("No se recibió archivo");
        }

        try {

            // Ruta absoluta: carpeta fija en tu proyecto Java
            String uploadDir =
                    System.getProperty("user.dir") + "/uploads/";

            File dir = new File(uploadDir);

            if (!dir.exists()) {
                dir.mkdirs();
            }

            String filePath =
                    uploadDir + file.getOriginalFilename();

            file.transferTo(new File(filePath));

            // Guardar la ruta relativa en la BD
            String fotoUrl =
                    "/uploads/" + file.getOriginalFilename();

            madrillaService.actualizarFoto(
                    placa,
                    fotoUrl
            );

            // Devolver la URL completa al cliente
            String urlCompleta =
                    "http://localhost:9494" + fotoUrl;

            return ResponseEntity.ok(urlCompleta);

        } catch (IOException e) {

            return ResponseEntity
                    .status(500)
                    .body(
                            "Error al guardar la foto: "
                                    + e.getMessage()
                    );
        }
    }
}