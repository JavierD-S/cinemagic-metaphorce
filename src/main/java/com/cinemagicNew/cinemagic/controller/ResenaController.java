package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.ResenaRequestDTO;
import com.cinemagicNew.cinemagic.dto.ResenaResponseDTO;
import com.cinemagicNew.cinemagic.service.ResenaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resenas")
public class ResenaController {

    private final ResenaService resenaService;

    public ResenaController(ResenaService resenaService) {
        this.resenaService = resenaService;
    }

    @PostMapping
    public ResponseEntity<ResenaResponseDTO> crearResena(@RequestBody ResenaRequestDTO dto) {
        return ResponseEntity.ok(resenaService.crearResena(dto));
    }

    @GetMapping
    public ResponseEntity<List<ResenaResponseDTO>> listarResenas() {
        return ResponseEntity.ok(resenaService.listarResenas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResenaResponseDTO> obtenerResenaPorId(@PathVariable Long id) {
        return ResponseEntity.ok(resenaService.obtenerResenaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResenaResponseDTO> actualizarResena(@PathVariable Long id, @RequestBody ResenaRequestDTO dto) {
        return ResponseEntity.ok(resenaService.actualizarResena(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarResena(@PathVariable Long id) {
        resenaService.eliminarResena(id);
        return ResponseEntity.noContent().build();
    }

    // Listar reseñas por película
    @GetMapping("/pelicula/{peliculaId}")
    public ResponseEntity<List<ResenaResponseDTO>> listarPorPelicula(@PathVariable Long peliculaId) {
        return ResponseEntity.ok(resenaService.listarResenasPorPelicula(peliculaId));
    }

    // Listar reseñas por usuario
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ResenaResponseDTO>> listarPorUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(resenaService.listarResenasPorUsuario(usuarioId));
    }
}
