package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.PeliculaRequestDTO;
import com.cinemagicNew.cinemagic.dto.PeliculaResponseDTO;
import com.cinemagicNew.cinemagic.service.PeliculaService;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/peliculas")
public class PeliculaController {

    private final PeliculaService peliculaService;
    private final UsuarioService usuarioService;

    public PeliculaController(PeliculaService peliculaService, UsuarioService usuarioService) {
        this.peliculaService = peliculaService;
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<PeliculaResponseDTO> crearPelicula(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @Valid @RequestBody PeliculaRequestDTO dto) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(peliculaService.crearPelicula(dto));
    }

    @GetMapping
    public ResponseEntity<List<PeliculaResponseDTO>> listarPeliculas() {
        // Este endpoint es público, no requiere validación de rol
        return ResponseEntity.ok(peliculaService.listarPeliculas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> obtenerPeliculaPorId(@PathVariable Long id) {
        // Este endpoint es público, no requiere validación de rol
        return ResponseEntity.ok(peliculaService.obtenerPeliculaPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaResponseDTO> actualizarPelicula(@RequestHeader("X-Usuario-Id") Long usuarioId,
                                                                  @PathVariable Long id,
                                                                  @RequestBody PeliculaRequestDTO dto) {
        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }
        return ResponseEntity.ok(peliculaService.actualizarPelicula(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPelicula(@RequestHeader("X-Usuario-Id") Long usuarioId,
                                                 @PathVariable Long id) {
        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }
        peliculaService.eliminarPelicula(id);
        return ResponseEntity.noContent().build();
    }
}
