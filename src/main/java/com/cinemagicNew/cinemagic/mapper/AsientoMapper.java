package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.AsientoRequestDTO;
import com.cinemagicNew.cinemagic.dto.AsientoResponseDTO;
import com.cinemagicNew.cinemagic.model.Asiento;
import org.springframework.stereotype.Component;

@Component
public class AsientoMapper {

    public AsientoMapper() {}

    // Convierte entidad a DTO de respuesta
    public AsientoResponseDTO toDTO(Asiento asiento) {
        AsientoResponseDTO dto = new AsientoResponseDTO();
        dto.setId(asiento.getId());
        dto.setFila(asiento.getFila());
        dto.setNumero(asiento.getNumero());
        dto.setOcupado(asiento.isOcupado());
        dto.setCodigo(asiento.getCodigo());
        dto.setSalaId(asiento.getSala() != null ? asiento.getSala().getId() : null);
        dto.setNombreSala(asiento.getSala() != null ? asiento.getSala().getNombre() : null);
        return dto;
    }

    // Convierte DTO de petición a entidad
    public Asiento toEntity(AsientoRequestDTO dto) {
        Asiento asiento = new Asiento();
        asiento.setFila(dto.getFila());
        asiento.setNumero(dto.getNumero());
        asiento.setOcupado(dto.isOcupado());
        return asiento;
    }
}
