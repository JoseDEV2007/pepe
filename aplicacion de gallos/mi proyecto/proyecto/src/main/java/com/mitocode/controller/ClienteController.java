
        package com.mitocode.controller;

import com.mitocode.dto.ClienteDTO;
import com.mitocode.model.Cliente;
import com.mitocode.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@CrossOrigin(origins = "http://localhost:5197")
@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private IClienteService clienteService;

    // ============================================================
    // LISTAR TODOS
    // ============================================================

    @GetMapping
    public ResponseEntity<List<Cliente>> listarClientes() {
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    // ============================================================
    // OBTENER POR ID
    // ============================================================

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerClientePorId(
            @PathVariable Long id) {

        Cliente cliente = clienteService.obtenerClientePorId(id);

        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        }

        return ResponseEntity.notFound().build();
    }

    // ============================================================
    // CREAR
    // ============================================================

    @PostMapping
    public ResponseEntity<Cliente> guardarCliente(
            @RequestBody Cliente cliente) {

        Cliente nuevo = clienteService.guardarCliente(cliente);

        System.out.println("CLIENTE CREADO:");
        System.out.println("ID: " + nuevo.getId());
        System.out.println("NOMBRE: " + nuevo.getNombre());
        System.out.println("CORREO: " + nuevo.getCorreo());

        return ResponseEntity.ok(nuevo);
    }

    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {

        Cliente actualizado =
                clienteService.actualizarCliente(id, cliente);

        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        }

        return ResponseEntity.notFound().build();
    }

    // ============================================================
    // ELIMINAR
    // ============================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(
            @PathVariable Long id) {

        clienteService.eliminarCliente(id);

        return ResponseEntity.noContent().build();
    }

    // ============================================================
    // BUSCAR POR CORREO
    // ============================================================

    @GetMapping("/correo/{correo}")
    public ResponseEntity<Cliente> obtenerClientePorCorreo(
            @PathVariable String correo) {

        Cliente cliente =
                clienteService.obtenerClientePorCorreo(correo);

        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        }

        return ResponseEntity.notFound().build();
    }

    // ============================================================
    // LOGIN
    // ============================================================

    @PostMapping("/login")
    public ResponseEntity<ClienteDTO> iniciarSesion(
            @RequestBody Cliente cliente) {

        // ============================================================
        // 1. BUSCAR CLIENTE POR CORREO
        // ============================================================

        Cliente clienteExistente =
                clienteService.obtenerClientePorCorreo(cliente.getCorreo());

        // ============================================================
        // 2. SI EXISTE Y ESTÁ BLOQUEADO
        // ============================================================

        if (clienteExistente != null &&
                clienteExistente.isBloqueado()) {

            System.out.println(
                    "🚫 CLIENTE BLOQUEADO: "
                            + clienteExistente.getCorreo()
            );

            return ResponseEntity.status(403).build();
        }

        // ============================================================
        // 3. INTENTAR LOGIN NORMAL
        // ============================================================

        Cliente resultado = clienteService.iniciarSesion(
                cliente.getCorreo(),
                cliente.getContraseña()
        );

        // ============================================================
        // 4. LOGIN CORRECTO
        // ============================================================

        if (resultado != null) {

            ClienteDTO dto = new ClienteDTO();

            dto.setId(resultado.getId());
            dto.setNombre(resultado.getNombre());
            dto.setCorreo(resultado.getCorreo());

            return ResponseEntity.ok(dto);
        }

        // ============================================================
        // 5. CORREO O CONTRASEÑA INCORRECTOS
        // ============================================================

        return ResponseEntity.status(401).build();
    }

    // ============================================================
    // 🔐 RECUPERAR CONTRASEÑA - GENERAR CÓDIGO
    // ============================================================

    @PostMapping("/recuperar")
    public ResponseEntity<Void> generarCodigoRecuperacion(
            @RequestParam String correo) {

        Cliente cliente =
                clienteService.obtenerClientePorCorreo(correo);

        if (cliente == null) {
            return ResponseEntity.notFound().build();
        }

        clienteService.generarCodigoRecuperacion(correo);

        return ResponseEntity.ok().build();
    }

    // ============================================================
    // 🔐 VERIFICAR CÓDIGO DE RECUPERACIÓN
    // ============================================================

    @PostMapping("/recuperar/verificar")
    public ResponseEntity<Void> verificarCodigoRecuperacion(
            @RequestParam String correo,
            @RequestParam String codigo) {

        boolean valido =
                clienteService.verificarCodigoRecuperacion(
                        correo,
                        codigo
                );

        if (valido) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.status(400).build();
    }

    // ============================================================
    // 🔐 CAMBIAR CONTRASEÑA
    // ============================================================

    @PutMapping("/recuperar/cambiar")
    public ResponseEntity<Void> cambiarContraseña(
            @RequestParam String correo,
            @RequestParam String codigo,
            @RequestParam String nuevaContraseña) {

        boolean valido =
                clienteService.verificarCodigoRecuperacion(
                        correo,
                        codigo
                );

        if (!valido) {
            return ResponseEntity.status(400).build();
        }

        clienteService.cambiarContraseña(
                correo,
                codigo,
                nuevaContraseña
        );

        return ResponseEntity.ok().build();
    }

    // ============================================================
    // 🚫 BLOQUEAR CLIENTE
    // ============================================================

    @PutMapping("/{id}/bloquear")
    public ResponseEntity<Cliente> bloquearCliente(
            @PathVariable Long id) {

        Cliente cliente = clienteService.bloquearCliente(id);

        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        }

        return ResponseEntity.notFound().build();
    }

    // ============================================================
    // ✅ DESBLOQUEAR CLIENTE
    // ============================================================

    @PutMapping("/{id}/desbloquear")
    public ResponseEntity<Cliente> desbloquearCliente(
            @PathVariable Long id) {

        Cliente cliente = clienteService.desbloquearCliente(id);

        if (cliente != null) {
            return ResponseEntity.ok(cliente);
        }

        return ResponseEntity.notFound().build();
    }
}
