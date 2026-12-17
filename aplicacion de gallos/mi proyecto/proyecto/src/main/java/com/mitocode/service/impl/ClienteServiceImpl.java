package com.mitocode.service.impl;

import com.mitocode.model.Cliente;
import com.mitocode.repo.IClienteRepo;
import com.mitocode.service.IClienteService;
import com.mitocode.service.ICorreoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.List;

@Service
public class ClienteServiceImpl implements IClienteService {

    @Autowired
    private IClienteRepo clienteRepo;

    // 📧 SERVICIO DE CORREO
    @Autowired
    private ICorreoService correoService;


    @Override
    public List<Cliente> listarClientes() {
        return clienteRepo.findAll();
    }

    @Override
    public Cliente obtenerClientePorId(Long id) {
        return clienteRepo.findById(id).orElse(null);
    }

    @Override
    public Cliente guardarCliente(Cliente cliente) {

        return clienteRepo.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Long id, Cliente cliente) {

        Cliente existente = clienteRepo.findById(id).orElse(null);

        if (existente != null) {

            existente.setNombre(cliente.getNombre());
            existente.setCorreo(cliente.getCorreo());

            // 🔐 Actualizar contraseña si se envía
            if (cliente.getContraseña() != null &&
                    !cliente.getContraseña().isEmpty()) {

                existente.setContraseña(cliente.getContraseña());
            }

            return clienteRepo.save(existente);
        }

        return null;
    }

    @Override
    public void eliminarCliente(Long id) {
        clienteRepo.deleteById(id);
    }

    // ============================================================
    // 🔐 BUSCAR POR CORREO
    // ============================================================

    @Override
    public Cliente obtenerClientePorCorreo(String correo) {

        return clienteRepo.findByCorreo(correo).orElse(null);
    }

    // ============================================================
    // 🔐 INICIAR SESIÓN
    // ============================================================

    @Override
    public Cliente iniciarSesion(String correo, String contraseña) {

        System.out.println("===== LOGIN SERVICE =====");
        System.out.println("Correo recibido: [" + correo + "]");
        System.out.println("Contraseña recibida: [" + contraseña + "]");

        Cliente cliente = clienteRepo
                .findByCorreo(correo)
                .orElse(null);

        if (cliente == null) {
            System.out.println("❌ NO SE ENCONTRO EL CLIENTE");
            return null;
        }

        System.out.println("✅ CLIENTE ENCONTRADO");
        System.out.println("ID BD: " + cliente.getId());
        System.out.println("Nombre BD: [" + cliente.getNombre() + "]");
        System.out.println("Correo BD: [" + cliente.getCorreo() + "]");
        System.out.println("Contraseña BD: [" + cliente.getContraseña() + "]");
        System.out.println("Bloqueado: " + cliente.isBloqueado());

        // ========================================================
        // 🚫 COMPROBAR SI EL CLIENTE ESTA BLOQUEADO
        // ========================================================

        if (cliente.isBloqueado()) {
            System.out.println("🚫 CLIENTE BLOQUEADO");
            return null;
        }

        if (!cliente.getContraseña().equals(contraseña)) {
            System.out.println("❌ CONTRASEÑA INCORRECTA");
            return null;
        }

        System.out.println("✅ LOGIN CORRECTO");

        return cliente;
    }

    // ============================================================
    // 🚫 BLOQUEAR CLIENTE
    // ============================================================

    @Override
    public Cliente bloquearCliente(Long id) {

        Cliente cliente = clienteRepo.findById(id).orElse(null);

        if (cliente == null) {
            return null;
        }

        cliente.setBloqueado(true);

        return clienteRepo.save(cliente);
    }

    // ============================================================
    // ✅ DESBLOQUEAR CLIENTE
    // ============================================================

    @Override
    public Cliente desbloquearCliente(Long id) {

        Cliente cliente = clienteRepo.findById(id).orElse(null);

        if (cliente == null) {
            return null;
        }

        cliente.setBloqueado(false);

        return clienteRepo.save(cliente);
    }


    // ============================================================
    // 🔐 RECUPERACIÓN DE CONTRASEÑA
    // ============================================================

    @Override
    public void generarCodigoRecuperacion(String correo) {

        Cliente cliente = clienteRepo
                .findByCorreo(correo)
                .orElse(null);

        if (cliente == null) {
            return;
        }

        // Generar código de 6 dígitos
        String codigo = String.format(
                "%06d",
                new Random().nextInt(1000000)
        );

        // Guardar código
        cliente.setCodigoRecuperacion(codigo);

        // El código será válido durante 10 minutos
        cliente.setExpiracionCodigo(
                LocalDateTime.now().plusMinutes(10)
        );

        clienteRepo.save(cliente);

        // ========================================================
        // 📧 ENVIAR CÓDIGO AL CORREO
        // ========================================================

        boolean enviado = correoService.enviarCodigo(
                cliente.getCorreo(),
                codigo
        );

        // ========================================================
        // MOSTRAR INFORMACIÓN EN CONSOLA
        // ========================================================

        System.out.println("=================================");
        System.out.println("🔐 CÓDIGO DE RECUPERACIÓN");
        System.out.println("Correo: " + correo);
        System.out.println("Código: " + codigo);
        System.out.println("Expira: " + cliente.getExpiracionCodigo());

        if (enviado) {
            System.out.println("✅ CORREO ENVIADO CORRECTAMENTE");
        } else {
            System.out.println("❌ NO SE PUDO ENVIAR EL CORREO");
        }

        System.out.println("=================================");
    }


    @Override
    public boolean verificarCodigoRecuperacion(
            String correo,
            String codigo) {

        Cliente cliente = clienteRepo
                .findByCorreo(correo)
                .orElse(null);

        if (cliente == null) {
            return false;
        }

        // No existe código
        if (cliente.getCodigoRecuperacion() == null ||
                cliente.getExpiracionCodigo() == null) {

            return false;
        }

        // Código incorrecto
        if (!cliente.getCodigoRecuperacion().equals(codigo)) {
            return false;
        }

        // Código expirado
        if (LocalDateTime.now()
                .isAfter(cliente.getExpiracionCodigo())) {

            return false;
        }

        return true;
    }


    @Override
    public void cambiarContraseña(
            String correo,
            String codigo,
            String nuevaContraseña) {

        Cliente cliente = clienteRepo
                .findByCorreo(correo)
                .orElse(null);

        if (cliente == null) {
            return;
        }

        // Verificar código antes de cambiar contraseña
        if (!verificarCodigoRecuperacion(correo, codigo)) {
            return;
        }

        // Cambiar contraseña
        cliente.setContraseña(nuevaContraseña);

        // Invalidar código después de utilizarlo
        cliente.setCodigoRecuperacion(null);
        cliente.setExpiracionCodigo(null);

        clienteRepo.save(cliente);

        System.out.println("✅ CONTRASEÑA CAMBIADA CORRECTAMENTE");
    }
}