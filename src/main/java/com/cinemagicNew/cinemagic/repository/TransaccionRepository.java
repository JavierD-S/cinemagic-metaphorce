package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Transaccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaccionRepository extends JpaRepository<Transaccion, Long> {
}
