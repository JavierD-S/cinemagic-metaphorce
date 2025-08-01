package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.SalaRequestDTO;
import com.cinemagicNew.cinemagic.mapper.SalaMapper;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.model.SalaTipo;
import com.cinemagicNew.cinemagic.repository.AsientoRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class SalaServiceImplTestSala {

    private SalaRepository salaRepository;
    private AsientoRepository asientoRepository;
    private SalaMapper salaMapper;
    private SalaServiceImpl salaService;

    @BeforeEach
    public void setUp() {
        salaRepository = mock(SalaRepository.class);
        asientoRepository = mock(AsientoRepository.class);
        salaMapper = new SalaMapper();
        salaService = new SalaServiceImpl(salaRepository, salaMapper, asientoRepository);
    }

    @Test
    public void testCrearSala() {
        SalaRequestDTO dto = new SalaRequestDTO();
        dto.setNombre("VIP");
        dto.setNivel("VIP");  // Sigue siendo String en el DTO
        dto.setCapacidad(50);
        dto.setAsientosPorFila(10);

        Sala sala = new Sala();
        sala.setId(1L);
        sala.setNombre(dto.getNombre());
        sala.setNivel(SalaTipo.VIP); // En la entidad usas el enum
        sala.setCapacidad(dto.getCapacidad());

        when(salaRepository.save(any(Sala.class))).thenReturn(sala);
        when(asientoRepository.saveAll(any())).thenReturn(null);

        var response = salaService.crearSala(dto);

        assertNotNull(response);
        assertEquals("VIP", response.getNivel());  // DTO respuesta tiene String "VIP"
        assertEquals("VIP", response.getNombre());
    }

    @Test
    public void testListarSalas() {
        Sala sala = new Sala();
        sala.setId(1L);
        sala.setNombre("VIP");
        sala.setNivel(SalaTipo.VIP);

        when(salaRepository.findAll()).thenReturn(List.of(sala));

        var lista = salaService.listarSalas();

        assertFalse(lista.isEmpty());
        assertEquals("VIP", lista.get(0).getNivel());
        assertEquals("VIP", lista.get(0).getNombre());
    }

    @Test
    public void testObtenerSalaPorId() {
        Sala sala = new Sala();
        sala.setId(1L);
        sala.setNombre("VIP");
        sala.setNivel(SalaTipo.VIP);

        when(salaRepository.findById(1L)).thenReturn(Optional.of(sala));

        var response = salaService.obtenerSalaPorId(1L);

        assertNotNull(response);
        assertEquals("VIP", response.getNivel());
        assertEquals("VIP", response.getNombre());
    }
}
