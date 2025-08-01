package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AsientoRepository extends JpaRepository<Asiento, Long> {
    //Método para buscar asientos por sala (útil para listar asientos en una sala específica)
    List<Asiento> findBySalaId(Long salaId);
}
