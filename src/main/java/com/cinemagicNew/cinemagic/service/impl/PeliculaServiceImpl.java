package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.PeliculaRequestDTO;
import com.cinemagicNew.cinemagic.dto.PeliculaResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.PeliculaMapper;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.repository.PeliculaRepository;
import com.cinemagicNew.cinemagic.service.PeliculaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PeliculaServiceImpl implements PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final PeliculaMapper peliculaMapper;

    public PeliculaServiceImpl(PeliculaRepository peliculaRepository, PeliculaMapper peliculaMapper) {
        this.peliculaRepository = peliculaRepository;
        this.peliculaMapper = peliculaMapper;
    }

    @Override
    public PeliculaResponseDTO crearPelicula(PeliculaRequestDTO dto) {
        Pelicula pelicula = peliculaMapper.toEntity(dto);
        return peliculaMapper.toDTO(peliculaRepository.save(pelicula));
    }

    @Override
    public List<PeliculaResponseDTO> listarPeliculas() {
        return peliculaRepository.findAll().stream()
                .map(peliculaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PeliculaResponseDTO obtenerPeliculaPorId(Long id) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + id));
        return peliculaMapper.toDTO(pelicula);
    }

    @Override
    public PeliculaResponseDTO actualizarPelicula(Long id, PeliculaRequestDTO dto) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + id));
        peliculaMapper.actualizarEntidad(pelicula, dto);
        pelicula = peliculaRepository.save(pelicula);
        return peliculaMapper.toDTO(pelicula);
    }

    @Override
    public void eliminarPelicula(Long id) {
        Pelicula pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + id));
        peliculaRepository.delete(pelicula);
    }
}
