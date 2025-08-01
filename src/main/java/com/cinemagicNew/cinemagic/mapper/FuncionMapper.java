package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.FuncionRequestDTO;
import com.cinemagicNew.cinemagic.dto.FuncionResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.model.Funcion;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.repository.PeliculaRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import org.springframework.stereotype.Component;

@Component
public class FuncionMapper {

    private final PeliculaRepository peliculaRepository;
    private final SalaRepository salaRepository;

    public FuncionMapper(PeliculaRepository peliculaRepository, SalaRepository salaRepository) {
        this.peliculaRepository = peliculaRepository;
        this.salaRepository = salaRepository;
    }

    public Funcion toEntity(FuncionRequestDTO dto) {
        Funcion funcion = new Funcion();

        Pelicula pelicula = peliculaRepository.findById(dto.getPelicula())
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + dto.getPelicula()));

        Sala sala = salaRepository.findById(dto.getSala())
                .orElseThrow(() -> new RecursoNoEncontradoException("Sala no encontrada con id: " + dto.getSala()));

        funcion.setPelicula(pelicula);
        funcion.setSala(sala);
        funcion.setFechaHora(dto.getFechaHora());

        return funcion;
    }

    public FuncionResponseDTO toDto(Funcion funcion) {
        FuncionResponseDTO dto = new FuncionResponseDTO();

        dto.setId(funcion.getId());

        dto.setPeliculaId(funcion.getPelicula().getId());
        dto.setPeliculaTitulo(funcion.getPelicula().getTitulo());

        dto.setSalaId(funcion.getSala().getId());
        dto.setSalaNombre(funcion.getSala().getNombre());

        dto.setFechaHora(funcion.getFechaHora());

        dto.setTipoSala(funcion.getSala().getNivel() != null ? funcion.getSala().getNivel().name() : null);

        return dto;
    }

    public void actualizarEntidad(Funcion funcion, FuncionRequestDTO dto) {
        Pelicula pelicula = peliculaRepository.findById(dto.getPelicula())
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + dto.getPelicula()));

        Sala sala = salaRepository.findById(dto.getSala())
                .orElseThrow(() -> new RecursoNoEncontradoException("Sala no encontrada con id: " + dto.getSala()));

        funcion.setPelicula(pelicula);
        funcion.setSala(sala);
        funcion.setFechaHora(dto.getFechaHora());
    }
}
