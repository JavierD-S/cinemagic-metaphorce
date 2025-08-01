package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.FuncionRequestDTO;
import com.cinemagicNew.cinemagic.dto.FuncionResponseDTO;

import java.util.List;

public interface FuncionService {
    FuncionResponseDTO crearFuncion(FuncionRequestDTO funcionDTO);
    List<FuncionResponseDTO> listarFunciones();
    FuncionResponseDTO obtenerFuncionPorId(Long id);
    FuncionResponseDTO actualizarFuncion(Long id, FuncionRequestDTO funcionDTO);
    void eliminarFuncion(Long id);
    List<String> obtenerResumenBoletosPorFuncion(Long funcionId);
}
