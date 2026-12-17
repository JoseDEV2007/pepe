package com.mitocode.service;

import com.mitocode.model.Contacto;

public interface IContactoService {

    // Obtener los datos de contacto del administrador
    Contacto obtenerContacto();

    // Guardar o actualizar los datos de contacto
    Contacto guardarContacto(Contacto contacto);
}