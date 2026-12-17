package com.mitocode.repo;

import com.mitocode.model.Tiempo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ITiempoRepo extends JpaRepository<Tiempo, Long> {

    // 🔹 Consultas personalizadas si lo necesitas
    List<Tiempo> findByEntrenamientoId(Long entrenamientoId);
}
