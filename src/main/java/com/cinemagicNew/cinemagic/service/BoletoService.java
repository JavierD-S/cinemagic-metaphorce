package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.BoletoRequestDTO;
import com.cinemagicNew.cinemagic.dto.BoletoResponseDTO;

import java.util.List;
import java.util.Map;

/**
 * Servicio para manejo de boletos.
 */
public interface BoletoService {

    // Método para crear un nuevo boleto
    BoletoResponseDTO crearBoleto(BoletoRequestDTO dto);

    // Listar todos los boletos
    List<BoletoResponseDTO> listarBoletos();

    // Listar boletos por usuario
    List<BoletoResponseDTO> listarBoletosPorUsuario(Long usuarioId);

    // Listar boletos por función
    List<BoletoResponseDTO> listarBoletosPorFuncion(Long funcionId);

    // Reporte de ventas por película (clave = título, valor = cantidad de boletos)
    Map<String, Long> obtenerVentasPorPelicula();

    // Reporte de ventas por sala (clave = nombre de sala, valor = cantidad de boletos)
    Map<String, Long> obtenerVentasPorSala();
}
