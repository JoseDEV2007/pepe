package com.mitocode.service;

import com.mitocode.model.Admin;

public interface IAdminService {

    Admin iniciarSesion(String correo, String contraseña);

}