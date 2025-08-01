package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Puedes agregar consultas personalizadas si lo necesitas
}
