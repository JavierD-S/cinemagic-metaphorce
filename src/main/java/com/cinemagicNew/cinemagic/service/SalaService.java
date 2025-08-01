package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.SalaRequestDTO;
import com.cinemagicNew.cinemagic.dto.SalaResponseDTO;

import java.util.List;

public interface SalaService {

    SalaResponseDTO crearSala(SalaRequestDTO dto);

    List<SalaResponseDTO> listarSalas();

    SalaResponseDTO obtenerSalaPorId(Long id);

    SalaResponseDTO actualizarSala(Long id, SalaRequestDTO dto);

    void eliminarSala(Long id);
}
