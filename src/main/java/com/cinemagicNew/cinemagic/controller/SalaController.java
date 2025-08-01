package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.SalaRequestDTO;
import com.cinemagicNew.cinemagic.dto.SalaResponseDTO;
import com.cinemagicNew.cinemagic.service.SalaService;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salas") // Ruta base: http://localhost:8080/salas
public class SalaController {

    private final SalaService salaService;
    private final UsuarioService usuarioService;

    // Constructor que inyecta los servicios
    public SalaController(SalaService salaService, UsuarioService usuarioService) {
        this.salaService = salaService;
        this.usuarioService = usuarioService;
    }

    // ✅ Crear nueva sala (solo admins pueden hacerlo)
    @PostMapping
    public ResponseEntity<SalaResponseDTO> crearSala(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @RequestBody SalaRequestDTO dto) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // Prohibido si no es admin
        }

        SalaResponseDTO nuevaSala = salaService.crearSala(dto);
        return ResponseEntity.ok(nuevaSala); // Devuelve la sala creada
    }

    // ✅ Obtener lista de todas las salas (público)
    @GetMapping
    public ResponseEntity<List<SalaResponseDTO>> listarSalas() {
        List<SalaResponseDTO> salas = salaService.listarSalas();
        return ResponseEntity.ok(salas); // Devuelve la lista de salas
    }

    // ✅ Obtener una sala por su ID (público)
    @GetMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> obtenerSalaPorId(@PathVariable Long id) {
        SalaResponseDTO sala = salaService.obtenerSalaPorId(id);
        if (sala == null) {
            return ResponseEntity.notFound().build(); // Devuelve 404 si no existe
        }
        return ResponseEntity.ok(sala); // Devuelve la sala
    }

    // ✅ Actualizar sala por ID (solo admin)
    @PutMapping("/{id}")
    public ResponseEntity<SalaResponseDTO> actualizarSala(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @PathVariable Long id,
            @RequestBody SalaRequestDTO dto) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // Prohibido si no es admin
        }

        SalaResponseDTO actualizada = salaService.actualizarSala(id, dto);
        return ResponseEntity.ok(actualizada); // Devuelve la sala actualizada
    }

    // ✅ Eliminar una sala por ID (solo admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSala(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @PathVariable Long id) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build(); // Prohibido si no es admin
        }

        salaService.eliminarSala(id);
        return ResponseEntity.noContent().build(); // 204 sin contenido
    }
}
