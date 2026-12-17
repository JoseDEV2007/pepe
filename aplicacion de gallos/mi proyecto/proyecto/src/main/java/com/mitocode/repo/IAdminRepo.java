package com.mitocode.repo;

import com.mitocode.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAdminRepo extends JpaRepository<Admin, Long> {

    Admin findByCorreo(String correo);

}