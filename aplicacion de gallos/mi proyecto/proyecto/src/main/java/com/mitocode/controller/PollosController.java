package com.mitocode.controller;

import com.mitocode.model.Pollos;
import com.mitocode.service.IPollosService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pollos")
public class PollosController {

    private final IPollosService service;

    public PollosController(IPollosService service) {
        this.service = service;
    }

    // 🔹 Crear un pollo
    @PostMapping
    public Pollos crear(@RequestBody Pollos pollo) {
        return service.crear(pollo);
    }

    // 🔹 Listar todos los pollos
    @GetMapping
    public List<Pollos> listar() {
        return service.listar();
    }

    // 🔹 Listar pollos por camada
    @GetMapping("/camada/{idCamada}")
    public List<Pollos> listarPorCamada(@PathVariable Integer idCamada) {
        return service.listarPorCamada(idCamada);
    }

    // 🔹 Actualizar un pollo por placa
    @PutMapping("/{placa}")
    public Pollos actualizar(@PathVariable String placa, @RequestBody Pollos pollo) {
        return service.actualizar(placa, pollo);
    }

    // 🔹 Eliminar un pollo por placa
    @DeleteMapping("/{placa}")
    public void eliminar(@PathVariable String placa) {
        service.eliminar(placa);
    }
}
