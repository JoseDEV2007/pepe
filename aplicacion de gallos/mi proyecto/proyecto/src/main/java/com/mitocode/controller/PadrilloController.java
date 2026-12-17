package com.mitocode.controller;

import com.mitocode.model.Padrillo;
import com.mitocode.service.IPadrilloService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/padrillos")
//@CrossOrigin(origins = "http://localhost:5197")
public class PadrilloController {

    private final IPadrilloService padrilloService;

    public PadrilloController(IPadrilloService padrilloService) {
        this.padrilloService = padrilloService;
    }

    // ============================================================
    // CREAR PADRILLO
    // ============================================================
    @PostMapping
    public ResponseEntity<Padrillo> crear(@Valid @RequestBody Padrillo padrillo) {
        Padrillo guardado = padrilloService.crear(padrillo);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // ============================================================
    // CREAR PADRILLO PARA UN CLIENTE
    // ============================================================
    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<Padrillo> crearParaCliente(
            @PathVariable Long clienteId,
            @Valid @RequestBody Padrillo padrillo) {
        Padrillo guardado = padrilloService.crear(padrillo, clienteId);
        return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
    }

    // ============================================================
    // LISTAR TODOS
    // ============================================================
    @GetMapping
    public ResponseEntity<List<Padrillo>> listar() {
        return ResponseEntity.ok(padrilloService.listar());
    }

    // ============================================================
    // LISTAR PADRILLOS DEL CLIENTE
    // ============================================================
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Padrillo>> listarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(padrilloService.listarPorCliente(clienteId));
    }

    // ============================================================
    // ACTUALIZAR
    // ============================================================
    @PutMapping("/{placa}")
    public ResponseEntity<Padrillo> actualizar(
            @PathVariable Integer placa,
            @Valid @RequestBody Padrillo padrillo) {
        return ResponseEntity.ok(padrilloService.actualizar(placa, padrillo));
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    @DeleteMapping("/{placa}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer placa) {
        padrilloService.eliminar(placa);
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
            return ResponseEntity.badRequest().body("No se recibió archivo");
        }

        try {
            String uploadDir = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String filePath = uploadDir + file.getOriginalFilename();
            file.transferTo(new File(filePath));

            String fotoUrl = "/uploads/" + file.getOriginalFilename();
            padrilloService.actualizarFoto(placa, fotoUrl);

            // Detectar tipo MIME
            String contentType = file.getContentType();
            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .header("Content-Type", contentType)
                    .body("http://localhost:9494" + fotoUrl);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al guardar la foto: " + e.getMessage());
        }
    }

}
