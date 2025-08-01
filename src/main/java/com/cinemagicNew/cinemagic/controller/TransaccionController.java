package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.TransaccionRequestDTO;
import com.cinemagicNew.cinemagic.dto.TransaccionResponseDTO;
import com.cinemagicNew.cinemagic.service.TransaccionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacciones")
public class TransaccionController {

    private final TransaccionService transaccionService;

    public TransaccionController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    @PostMapping
    public ResponseEntity<TransaccionResponseDTO> crearTransaccion(@RequestBody TransaccionRequestDTO dto) {
        return ResponseEntity.ok(transaccionService.crearTransaccion(dto));
    }
}
