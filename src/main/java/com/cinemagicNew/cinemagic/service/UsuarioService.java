package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.UsuarioRequestDTO;
import com.cinemagicNew.cinemagic.dto.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {

    UsuarioResponseDTO crearUsuario(UsuarioRequestDTO dto);

    List<UsuarioResponseDTO> listarUsuarios();

    UsuarioResponseDTO obtenerUsuarioPorId(Long id);

    UsuarioResponseDTO actualizarUsuario(Long id, UsuarioRequestDTO dto);

    void eliminarUsuario(Long id);

    // Nuevo método para verificar si un usuario es administrador
    boolean esAdmin(Long usuarioId);
}
