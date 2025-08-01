package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.PeliculaRequestDTO;
import com.cinemagicNew.cinemagic.dto.PeliculaResponseDTO;
import com.cinemagicNew.cinemagic.model.Pelicula;
import org.springframework.stereotype.Component;

@Component
public class PeliculaMapper {

    public Pelicula toEntity(PeliculaRequestDTO dto) {
        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setDescripcion(dto.getDescripcion());
        pelicula.setDuracion(dto.getDuracion());
        pelicula.setGenero(dto.getGenero());
        return pelicula;
    }

    public PeliculaResponseDTO toDTO(Pelicula pelicula) {
        PeliculaResponseDTO dto = new PeliculaResponseDTO();
        dto.setId(pelicula.getId());
        dto.setTitulo(pelicula.getTitulo());
        dto.setDescripcion(pelicula.getDescripcion());
        dto.setDuracion(pelicula.getDuracion());
        dto.setGenero(pelicula.getGenero());
        return dto;
    }

    // Actualiza la entidad existente con los datos del DTO (para update)
    public void actualizarEntidad(Pelicula pelicula, PeliculaRequestDTO dto) {
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setDescripcion(dto.getDescripcion());
        pelicula.setDuracion(dto.getDuracion());
        pelicula.setGenero(dto.getGenero());
    }
}
