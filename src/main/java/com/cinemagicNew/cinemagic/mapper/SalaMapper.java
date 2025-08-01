package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.SalaRequestDTO;
import com.cinemagicNew.cinemagic.dto.SalaResponseDTO;
import com.cinemagicNew.cinemagic.model.Asiento;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.model.SalaTipo;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SalaMapper {

    // Convierte de DTO a entidad
    public Sala toEntity(SalaRequestDTO dto) {
        if (dto == null) return null;

        Sala sala = new Sala();
        sala.setNombre(dto.getNombre());

        if (dto.getNivel() != null) {
            sala.setNivel(SalaTipo.valueOf(dto.getNivel().toUpperCase()));
        }

        sala.setCapacidad(dto.getCapacidad());
        return sala;
    }

    // Convierte de entidad a DTO
    public SalaResponseDTO toDTO(Sala sala) {
        if (sala == null) return null;

        SalaResponseDTO dto = new SalaResponseDTO();
        dto.setId(sala.getId());
        dto.setNombre(sala.getNombre());
        dto.setNivel(sala.getNivel() != null ? sala.getNivel().name() : null);
        dto.setCapacidad(sala.getCapacidad());

        // Llenamos la lista de asientos con formato "fila-numero"
        if (sala.getAsientos() != null) {
            List<String> asientosFormateados = sala.getAsientos().stream()
                    .map(a -> a.getFila() + "-" + a.getNumero())
                    .collect(Collectors.toList());
            dto.setAsientos(asientosFormateados);
        }

        return dto;
    }

    // Actualiza campos de la entidad con base en un DTO
    public void actualizarEntidad(Sala sala, SalaRequestDTO dto) {
        if (dto.getNombre() != null) {
            sala.setNombre(dto.getNombre());
        }
        if (dto.getNivel() != null) {
            sala.setNivel(SalaTipo.valueOf(dto.getNivel().toUpperCase()));
        }
        if (dto.getCapacidad() > 0) {
            sala.setCapacidad(dto.getCapacidad());
        }
    }
}
