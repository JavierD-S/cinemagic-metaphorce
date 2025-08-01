package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.UsuarioRequestDTO;
import com.cinemagicNew.cinemagic.dto.UsuarioResponseDTO;
import com.cinemagicNew.cinemagic.model.Usuario;
import com.cinemagicNew.cinemagic.model.UsuarioRol;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    // Convierte DTO de entrada a entidad Usuario
    public Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        usuario.setPassword(dto.getPassword());

        if (dto.getRol() != null) {
            usuario.setRol(UsuarioRol.valueOf(dto.getRol().toUpperCase()));
        } else {
            usuario.setRol(UsuarioRol.USUARIO); // Rol por defecto
        }

        return usuario;
    }

    // Convierte entidad Usuario a DTO de salida
    public UsuarioResponseDTO toDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setNombre(usuario.getNombre());
        dto.setEmail(usuario.getEmail());
        dto.setRol(usuario.getRol() != null ? usuario.getRol().name() : null);
        return dto;
    }

    // Actualiza entidad existente con DTO
    public void actualizarEntidad(Usuario usuario, UsuarioRequestDTO dto) {
        usuario.setNombre(dto.getNombre());
        usuario.setEmail(dto.getEmail());
        if (dto.getPassword() != null) {
            usuario.setPassword(dto.getPassword());
        }
        if (dto.getRol() != null) {
            usuario.setRol(UsuarioRol.valueOf(dto.getRol().toUpperCase()));
        }
    }
}
