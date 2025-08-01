package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.AsientoRequestDTO;
import com.cinemagicNew.cinemagic.dto.AsientoResponseDTO;

import java.util.List;

public interface AsientoService {
    AsientoResponseDTO crearAsiento(AsientoRequestDTO dto);
    List<AsientoResponseDTO> listarAsientos();
    List<AsientoResponseDTO> listarAsientosPorSala(Long salaId);
    AsientoResponseDTO actualizarEstadoOcupado(Long asientoId, boolean ocupado);
    AsientoResponseDTO obtenerAsientoPorId(Long asientoId);
}
