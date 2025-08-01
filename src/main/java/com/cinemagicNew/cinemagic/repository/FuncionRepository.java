package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Funcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FuncionRepository extends JpaRepository<Funcion, Long> {
}
