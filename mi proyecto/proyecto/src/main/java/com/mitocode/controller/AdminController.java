package com.mitocode.controller;

import com.mitocode.model.Admin;
import com.mitocode.service.IAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//@CrossOrigin(origins = "http://localhost:5197")
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private IAdminService adminService;

    // ============================================================
    // LOGIN ADMINISTRADOR
    // ============================================================

    @PostMapping("/login")
    public ResponseEntity<Admin> iniciarSesion(
            @RequestBody Admin admin) {

        Admin resultado = adminService.iniciarSesion(
                admin.getCorreo(),
                admin.getContraseña()
        );

        if (resultado != null) {
            return ResponseEntity.ok(resultado);
        }

        return ResponseEntity.status(401).build();
    }
}