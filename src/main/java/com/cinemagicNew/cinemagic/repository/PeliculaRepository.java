package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
}
