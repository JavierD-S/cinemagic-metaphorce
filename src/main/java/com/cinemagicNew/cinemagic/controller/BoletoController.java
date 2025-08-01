package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.BoletoRequestDTO;
import com.cinemagicNew.cinemagic.dto.BoletoResponseDTO;
import com.cinemagicNew.cinemagic.service.BoletoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Controlador para manejar operaciones relacionadas con boletos.
 */
@RestController
@RequestMapping("/api/boletos")
public class BoletoController {

    private final BoletoService boletoService;

    public BoletoController(BoletoService boletoService) {
        this.boletoService = boletoService;
    }

    // Crear un nuevo boleto
    @PostMapping
    public ResponseEntity<BoletoResponseDTO> crearBoleto(@RequestBody BoletoRequestDTO dto) {
        return ResponseEntity.ok(boletoService.crearBoleto(dto));
    }

    // Listar todos los boletos
    @GetMapping
    public ResponseEntity<List<BoletoResponseDTO>> listarBoletos() {
        return ResponseEntity.ok(boletoService.listarBoletos());
    }

    // Listar boletos por ID de usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<BoletoResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(boletoService.listarBoletosPorUsuario(usuarioId));
    }

    // Listar boletos por ID de función
    @GetMapping("/funcion/{funcionId}")
    public ResponseEntity<List<BoletoResponseDTO>> listarPorFuncion(@PathVariable Long funcionId) {
        return ResponseEntity.ok(boletoService.listarBoletosPorFuncion(funcionId));
    }

    // Reporte de ventas por película
    @GetMapping("/reporte/pelicula")
    public ResponseEntity<Map<String, Long>> reportePorPelicula() {
        return ResponseEntity.ok(boletoService.obtenerVentasPorPelicula());
    }

    // Reporte de ventas por sala
    @GetMapping("/reporte/sala")
    public ResponseEntity<Map<String, Long>> reportePorSala() {
        return ResponseEntity.ok(boletoService.obtenerVentasPorSala());
    }
}
