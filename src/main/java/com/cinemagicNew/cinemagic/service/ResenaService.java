package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.ResenaRequestDTO;
import com.cinemagicNew.cinemagic.dto.ResenaResponseDTO;

import java.util.List;

public interface ResenaService {

    ResenaResponseDTO crearResena(ResenaRequestDTO dto);

    List<ResenaResponseDTO> listarResenas();

    ResenaResponseDTO obtenerResenaPorId(Long id);

    ResenaResponseDTO actualizarResena(Long id, ResenaRequestDTO dto);

    void eliminarResena(Long id);

    List<ResenaResponseDTO> listarResenasPorPelicula(Long peliculaId);

    List<ResenaResponseDTO> listarResenasPorUsuario(Long usuarioId);
}
