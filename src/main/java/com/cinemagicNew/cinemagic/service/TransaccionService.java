package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.TransaccionRequestDTO;
import com.cinemagicNew.cinemagic.dto.TransaccionResponseDTO;

public interface TransaccionService {
    TransaccionResponseDTO crearTransaccion(TransaccionRequestDTO dto);
}
