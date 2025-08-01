package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.service.BoletoService;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controlador para generar reportes de ventas de boletos.
 */
@RestController
@RequestMapping("/reportes")
public class ReporteController {

    private final BoletoService boletoService;
    private final UsuarioService usuarioService;

    // Se inyectan ambos servicios necesarios
    public ReporteController(BoletoService boletoService, UsuarioService usuarioService) {
        this.boletoService = boletoService;
        this.usuarioService = usuarioService;
    }

    // Reporte de ventas por película (solo admin)
    @GetMapping("/pelicula")
    public ResponseEntity<Map<String, Long>> reportePorPelicula(
            @RequestHeader("X-Usuario-Id") Long usuarioId) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // No autorizado
        }

        return ResponseEntity.ok(boletoService.obtenerVentasPorPelicula());
    }

    // Reporte de ventas por sala (solo admin)
    @GetMapping("/sala")
    public ResponseEntity<Map<String, Long>> reportePorSala(
            @RequestHeader("X-Usuario-Id") Long usuarioId) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // No autorizado
        }

        return ResponseEntity.ok(boletoService.obtenerVentasPorSala());
    }
}
