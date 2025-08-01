package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.FuncionRequestDTO;
import com.cinemagicNew.cinemagic.dto.FuncionResponseDTO;
import com.cinemagicNew.cinemagic.service.FuncionService;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funciones")
public class FuncionController {

    private final FuncionService funcionService;
    private final UsuarioService usuarioService;

    public FuncionController(FuncionService funcionService, UsuarioService usuarioService) {
        this.funcionService = funcionService;
        this.usuarioService = usuarioService;
    }

    // Solo admin puede crear funciones
    @PostMapping
    public ResponseEntity<FuncionResponseDTO> crearFuncion(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @Valid @RequestBody FuncionRequestDTO dto) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }

        FuncionResponseDTO funcionCreada = funcionService.crearFuncion(dto);
        return ResponseEntity.ok(funcionCreada);
    }

    // Listar funciones accesible para todos
    @GetMapping
    public ResponseEntity<List<FuncionResponseDTO>> listarFunciones() {
        return ResponseEntity.ok(funcionService.listarFunciones());
    }

    // Obtener función por id accesible para todos
    @GetMapping("/{id}")
    public ResponseEntity<FuncionResponseDTO> obtenerFuncionPorId(@PathVariable Long id) {
        FuncionResponseDTO funcion = funcionService.obtenerFuncionPorId(id);
        return ResponseEntity.ok(funcion);
    }

    // Solo admin puede actualizar funciones
    @PutMapping("/{id}")
    public ResponseEntity<FuncionResponseDTO> actualizarFuncion(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @PathVariable Long id,
            @Valid @RequestBody FuncionRequestDTO dto) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }

        FuncionResponseDTO funcionActualizada = funcionService.actualizarFuncion(id, dto);
        return ResponseEntity.ok(funcionActualizada);
    }

    // Solo admin puede eliminar funciones
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFuncion(
            @RequestHeader("X-Usuario-Id") Long usuarioId,
            @PathVariable Long id) {

        if (!usuarioService.esAdmin(usuarioId)) {
            return ResponseEntity.status(403).build();
        }

        funcionService.eliminarFuncion(id);
        return ResponseEntity.noContent().build();
    }
}
