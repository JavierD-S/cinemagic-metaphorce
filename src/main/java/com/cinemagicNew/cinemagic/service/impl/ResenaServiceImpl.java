package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.ResenaRequestDTO;
import com.cinemagicNew.cinemagic.dto.ResenaResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.ResenaMapper;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.model.Resena;
import com.cinemagicNew.cinemagic.model.Usuario;
import com.cinemagicNew.cinemagic.repository.PeliculaRepository;
import com.cinemagicNew.cinemagic.repository.ResenaRepository;
import com.cinemagicNew.cinemagic.repository.UsuarioRepository;
import com.cinemagicNew.cinemagic.service.ResenaService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResenaServiceImpl implements ResenaService {

    private final ResenaRepository resenaRepository;
    private final UsuarioRepository usuarioRepository;
    private final PeliculaRepository peliculaRepository;
    private final ResenaMapper resenaMapper;

    public ResenaServiceImpl(ResenaRepository resenaRepository,
                             UsuarioRepository usuarioRepository,
                             PeliculaRepository peliculaRepository,
                             ResenaMapper resenaMapper) {
        this.resenaRepository = resenaRepository;
        this.usuarioRepository = usuarioRepository;
        this.peliculaRepository = peliculaRepository;
        this.resenaMapper = resenaMapper;
    }

    @Override
    public ResenaResponseDTO crearResena(ResenaRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + dto.getUsuarioId()));

        Pelicula pelicula = peliculaRepository.findById(dto.getPeliculaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + dto.getPeliculaId()));

        Resena resena = resenaMapper.toEntity(dto, usuario, pelicula);
        return resenaMapper.toDTO(resenaRepository.save(resena));
    }

    @Override
    public List<ResenaResponseDTO> listarResenas() {
        return resenaRepository.findAll().stream()
                .map(resenaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ResenaResponseDTO obtenerResenaPorId(Long id) {
        Resena resena = resenaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reseña no encontrada con id: " + id));
        return resenaMapper.toDTO(resena);
    }

    @Override
    public ResenaResponseDTO actualizarResena(Long id, ResenaRequestDTO dto) {
        Resena resena = resenaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reseña no encontrada con id: " + id));

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + dto.getUsuarioId()));

        Pelicula pelicula = peliculaRepository.findById(dto.getPeliculaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Película no encontrada con id: " + dto.getPeliculaId()));

        resenaMapper.actualizarEntidad(resena, dto, usuario, pelicula);
        return resenaMapper.toDTO(resenaRepository.save(resena));
    }

    @Override
    public void eliminarResena(Long id) {
        Resena resena = resenaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reseña no encontrada con id: " + id));
        resenaRepository.delete(resena);
    }

    @Override
    public List<ResenaResponseDTO> listarResenasPorPelicula(Long peliculaId) {
        return resenaRepository.findByPeliculaId(peliculaId).stream()
                .map(resenaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<ResenaResponseDTO> listarResenasPorUsuario(Long usuarioId) {
        return resenaRepository.findByUsuarioId(usuarioId).stream()
                .map(resenaMapper::toDTO)
                .collect(Collectors.toList());
    }
}
