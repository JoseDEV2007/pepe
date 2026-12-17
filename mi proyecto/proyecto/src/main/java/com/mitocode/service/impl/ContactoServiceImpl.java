package com.mitocode.service.impl;

import com.mitocode.model.Contacto;
import com.mitocode.repo.IContacto;
import com.mitocode.service.IContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ContactoServiceImpl implements IContactoService {

    @Autowired
    private IContacto contactoRepo;


    // ============================================================
    // OBTENER EL ÚLTIMO CONTACTO REGISTRADO
    // ============================================================

    @Override
    public Contacto obtenerContacto() {

        return contactoRepo
                .findAll()
                .stream()
                .max((c1, c2) ->
                        Long.compare(c1.getId(), c2.getId())
                )
                .orElse(null);
    }


    // ============================================================
    // GUARDAR CONTACTO
    // ============================================================

    @Override
    public Contacto guardarContacto(Contacto contacto) {

        return contactoRepo.save(contacto);
    }
}