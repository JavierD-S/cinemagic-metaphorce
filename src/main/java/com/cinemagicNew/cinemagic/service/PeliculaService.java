package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.PeliculaRequestDTO;
import com.cinemagicNew.cinemagic.dto.PeliculaResponseDTO;

import java.util.List;

public interface PeliculaService {

    PeliculaResponseDTO crearPelicula(PeliculaRequestDTO dto);

    List<PeliculaResponseDTO> listarPeliculas();

    PeliculaResponseDTO obtenerPeliculaPorId(Long id);

    PeliculaResponseDTO actualizarPelicula(Long id, PeliculaRequestDTO dto);

    void eliminarPelicula(Long id);
}
