package com.mitocode.repo;

import com.mitocode.model.Pollos;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IPollosRepo extends JpaRepository<Pollos, String> {

    // Listar pollos por camada
    List<Pollos> findByCamada_IdCamada(Integer idCamada);
}