package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.FuncionRequestDTO;
import com.cinemagicNew.cinemagic.model.Funcion;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.repository.BoletoRepository;
import com.cinemagicNew.cinemagic.repository.FuncionRepository;
import com.cinemagicNew.cinemagic.repository.PeliculaRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import com.cinemagicNew.cinemagic.mapper.FuncionMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class FuncionServiceImplTestFuncion {

    private FuncionRepository funcionRepository;
    private BoletoRepository boletoRepository;
    private PeliculaRepository peliculaRepository;
    private SalaRepository salaRepository;
    private FuncionMapper funcionMapper;
    private FuncionServiceImpl funcionService;

    @BeforeEach
    public void setUp() {
        funcionRepository = mock(FuncionRepository.class);
        boletoRepository = mock(BoletoRepository.class);
        peliculaRepository = mock(PeliculaRepository.class);
        salaRepository = mock(SalaRepository.class);

        funcionMapper = new FuncionMapper(peliculaRepository, salaRepository);

        funcionService = new FuncionServiceImpl(funcionRepository, funcionMapper, boletoRepository);
    }

    @Test
    public void testCrearFuncion() {
        Pelicula pelicula = new Pelicula();
        pelicula.setId(1L);
        Sala sala = new Sala();
        sala.setId(1L);

        when(peliculaRepository.findById(1L)).thenReturn(Optional.of(pelicula));
        when(salaRepository.findById(1L)).thenReturn(Optional.of(sala));

        FuncionRequestDTO dto = new FuncionRequestDTO();
        dto.setFechaHora(LocalDateTime.of(2025, 8, 1, 20, 0));
        dto.setSala(1L);
        dto.setPelicula(1L);

        Funcion funcionGuardada = new Funcion();
        funcionGuardada.setId(1L);
        funcionGuardada.setPelicula(pelicula);
        funcionGuardada.setSala(sala);
        funcionGuardada.setFechaHora(dto.getFechaHora());

        when(funcionRepository.save(any(Funcion.class))).thenReturn(funcionGuardada);

        var response = funcionService.crearFuncion(dto);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(1L, response.getSalaId());
        assertEquals(1L, response.getPeliculaId());
    }
}
