package com.mitocode.repo;

import com.mitocode.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IContacto extends JpaRepository<Contacto, Long> {
}