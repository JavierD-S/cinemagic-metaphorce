package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Boleto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoletoRepository extends JpaRepository<Boleto, Long> {
    // Buscar boletos por usuario (opcional)
    List<Boleto> findByUsuarioId(Long usuarioId);

    // Buscar boletos por funcion
    List<Boleto> findByFuncionId(Long funcionId);
}
