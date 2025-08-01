package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.PeliculaRequestDTO;
import com.cinemagicNew.cinemagic.mapper.PeliculaMapper;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.repository.PeliculaRepository;
import com.cinemagicNew.cinemagic.service.impl.PeliculaServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PeliculaServiceImplTestPelicula {

    private PeliculaRepository peliculaRepository;
    private PeliculaMapper peliculaMapper;
    private PeliculaServiceImpl peliculaService;

    @BeforeEach
    public void setUp() {
        peliculaRepository = mock(PeliculaRepository.class);
        peliculaMapper = new PeliculaMapper();
        peliculaService = new PeliculaServiceImpl(peliculaRepository, peliculaMapper);
    }

    @Test
    public void testCrearPelicula() {
        PeliculaRequestDTO dto = new PeliculaRequestDTO();
        dto.setTitulo("Titanic");
        dto.setDescripcion("Película romántica");
        dto.setDuracion(195);

        Pelicula pelicula = new Pelicula();
        pelicula.setId(1L);
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setDescripcion(dto.getDescripcion());
        pelicula.setDuracion(dto.getDuracion());

        when(peliculaRepository.save(any(Pelicula.class))).thenReturn(pelicula);

        var response = peliculaService.crearPelicula(dto);

        assertNotNull(response);
        assertEquals("Titanic", response.getTitulo());
    }

    @Test
    public void testListarPeliculas() {
        Pelicula pelicula = new Pelicula();
        pelicula.setId(1L);
        pelicula.setTitulo("Titanic");

        when(peliculaRepository.findAll()).thenReturn(List.of(pelicula));

        var lista = peliculaService.listarPeliculas();

        assertFalse(lista.isEmpty());
        assertEquals("Titanic", lista.get(0).getTitulo());
    }

    @Test
    public void testObtenerPeliculaPorId() {
        Pelicula pelicula = new Pelicula();
        pelicula.setId(1L);
        pelicula.setTitulo("Titanic");

        when(peliculaRepository.findById(1L)).thenReturn(Optional.of(pelicula));

        var response = peliculaService.obtenerPeliculaPorId(1L);

        assertNotNull(response);
        assertEquals("Titanic", response.getTitulo());
    }
}
