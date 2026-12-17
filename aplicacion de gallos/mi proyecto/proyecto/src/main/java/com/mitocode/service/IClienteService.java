package com.mitocode.service;

import com.mitocode.model.Cliente;
import java.util.List;

public interface IClienteService {

    // 🔹 Listar todos los clientes
    List<Cliente> listarClientes();

    // 🔹 Buscar cliente por ID
    Cliente obtenerClientePorId(Long id);

    // 🔹 Guardar un nuevo cliente
    Cliente guardarCliente(Cliente cliente);

    // 🔹 Actualizar cliente existente
    Cliente actualizarCliente(Long id, Cliente cliente);

    // 🔹 Eliminar cliente por ID
    void eliminarCliente(Long id);

    // 🔐 Buscar cliente por correo
    Cliente obtenerClientePorCorreo(String correo);

    // 🔐 Iniciar sesión
    Cliente iniciarSesion(String correo, String contraseña);


    // ============================================================
    // RECUPERACIÓN DE CONTRASEÑA
    // ============================================================

    // 📧 Generar código de recuperación
    void generarCodigoRecuperacion(String correo);

    // 🔑 Verificar código de recuperación
    boolean verificarCodigoRecuperacion(String correo, String codigo);

    // 🔐 Cambiar contraseña usando el código
    void cambiarContraseña(String correo, String codigo, String nuevaContraseña);


    // ============================================================
    // ADMINISTRADOR
    // ============================================================

    // 🚫 Bloquear cliente
    Cliente bloquearCliente(Long id);

    // ✅ Desbloquear cliente
    Cliente desbloquearCliente(Long id);
}