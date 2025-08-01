package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.AsientoRequestDTO;
import com.cinemagicNew.cinemagic.dto.AsientoResponseDTO;
import com.cinemagicNew.cinemagic.service.AsientoService;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador para endpoints relacionados con Asientos.
 */
@RestController
@RequestMapping("/api/asientos")
public class AsientoController {

    private final AsientoService asientoService;
    private final UsuarioService usuarioService;  // Necesitamos para validar rol

    public AsientoController(AsientoService asientoService, UsuarioService usuarioService) {
        this.asientoService = asientoService;
        this.usuarioService = usuarioService;
    }

    // Crear asiento solo para ADMIN
    @PostMapping
    public ResponseEntity<AsientoResponseDTO> crearAsiento(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @Valid @RequestBody AsientoRequestDTO dto) {

        // Verificamos que el usuario sea admin
        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // Forbidden
        }

        return ResponseEntity.ok(asientoService.crearAsiento(dto));
    }

    // Métodos sin restricción

    @GetMapping
    public ResponseEntity<List<AsientoResponseDTO>> listarAsientos() {
        return ResponseEntity.ok(asientoService.listarAsientos());
    }

    @GetMapping("/sala/{salaId}")
    public ResponseEntity<List<AsientoResponseDTO>> listarAsientosPorSala(@PathVariable Long salaId) {
        return ResponseEntity.ok(asientoService.listarAsientosPorSala(salaId));
    }

    @PatchMapping("/{id}/ocupado")
    public ResponseEntity<AsientoResponseDTO> actualizarEstadoOcupado(
            @PathVariable Long id,
            @RequestParam boolean ocupado) {
        return ResponseEntity.ok(asientoService.actualizarEstadoOcupado(id, ocupado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AsientoResponseDTO> obtenerAsientoPorId(@PathVariable Long id) {
        return ResponseEntity.ok(asientoService.obtenerAsientoPorId(id));
    }
}
