package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Resena;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findByPeliculaId(Long peliculaId);

    List<Resena> findByUsuarioId(Long usuarioId);
}
