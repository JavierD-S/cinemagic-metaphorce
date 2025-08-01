package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.TransaccionResponseDTO;
import com.cinemagicNew.cinemagic.model.Transaccion;

public class TransaccionMapper {

    public static TransaccionResponseDTO toDTO(Transaccion transaccion) {
        TransaccionResponseDTO dto = new TransaccionResponseDTO();
        dto.setId(transaccion.getId());
        dto.setTitular(transaccion.getTitular());
        dto.setFecha(transaccion.getFecha());
        dto.setBoletoId(transaccion.getBoleto().getId());
        return dto;
    }
}
