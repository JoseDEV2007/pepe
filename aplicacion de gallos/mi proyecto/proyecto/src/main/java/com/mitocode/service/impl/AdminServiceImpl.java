package com.mitocode.service.impl;

import com.mitocode.model.Admin;
import com.mitocode.repo.IAdminRepo;
import com.mitocode.service.IAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements IAdminService {

    @Autowired
    private IAdminRepo adminRepo;

    @Override
    public Admin iniciarSesion(String correo, String contraseña) {

        Admin admin = adminRepo.findByCorreo(correo);

        if (admin != null &&
                admin.getContraseña().equals(contraseña)) {

            return admin;
        }

        return null;
    }
}