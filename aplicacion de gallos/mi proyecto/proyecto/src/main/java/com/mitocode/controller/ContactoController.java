package com.mitocode.controller;

import com.mitocode.model.Contacto;
import com.mitocode.service.IContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacto")
@CrossOrigin(origins = "http://localhost:5197")
public class ContactoController {

    @Autowired
    private IContactoService contactoService;

    @GetMapping
    public ResponseEntity<Contacto> obtenerContacto() {

        Contacto contacto = contactoService.obtenerContacto();

        if (contacto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(contacto);
    }

    @PutMapping
    public ResponseEntity<Contacto> guardarContacto(
            @RequestBody Contacto contacto) {

        Contacto contactoGuardado =
                contactoService.guardarContacto(contacto);

        return ResponseEntity.ok(contactoGuardado);
    }
}