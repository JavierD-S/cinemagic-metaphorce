package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.AsientoRequestDTO;
import com.cinemagicNew.cinemagic.dto.AsientoResponseDTO;
import com.cinemagicNew.cinemagic.mapper.AsientoMapper;
import com.cinemagicNew.cinemagic.model.Asiento;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.repository.AsientoRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AsientoServiceImplTestAsiento {

    private AsientoRepository asientoRepository;
    private SalaRepository salaRepository;
    private AsientoMapper asientoMapper;
    private AsientoServiceImpl asientoService;

    @BeforeEach
    public void setUp() {
        asientoRepository = mock(AsientoRepository.class);
        salaRepository = mock(SalaRepository.class);
        asientoMapper = new AsientoMapper();  // instancia real del mapper
        asientoService = new AsientoServiceImpl(asientoRepository, salaRepository, asientoMapper);
    }

    @Test
    public void testCrearAsiento() {
        Sala sala = new Sala();
        sala.setId(1L);
        sala.setNombre("Sala 1");

        AsientoRequestDTO dto = new AsientoRequestDTO();
        dto.setFila("A");
        dto.setNumero(1);
        dto.setOcupado(false);
        dto.setSalaId(1L);

        Asiento asientoGuardado = new Asiento();
        asientoGuardado.setId(1L);
        asientoGuardado.setFila(dto.getFila());
        asientoGuardado.setNumero(dto.getNumero());
        asientoGuardado.setOcupado(dto.isOcupado());
        asientoGuardado.setSala(sala);
        asientoGuardado.setCodigo("A1");

        when(salaRepository.findById(1L)).thenReturn(Optional.of(sala));
        when(asientoRepository.save(any(Asiento.class))).thenReturn(asientoGuardado);

        AsientoResponseDTO response = asientoService.crearAsiento(dto);

        assertNotNull(response);
        assertEquals("A", response.getFila());
        assertEquals(1, response.getNumero());
        assertEquals("A1", response.getCodigo());
        assertFalse(response.isOcupado());
        assertEquals("Sala 1", response.getNombreSala());
    }

    @Test
    public void testListarAsientos() {
        Sala sala = new Sala();
        sala.setId(1L);
        sala.setNombre("Sala 1");

        Asiento asiento = new Asiento();
        asiento.setId(1L);
        asiento.setFila("A");
        asiento.setNumero(1);
        asiento.setOcupado(false);
        asiento.setSala(sala);
        asiento.setCodigo("A1");

        when(asientoRepository.findAll()).thenReturn(List.of(asiento));

        List<AsientoResponseDTO> lista = asientoService.listarAsientos();

        assertFalse(lista.isEmpty());
        assertEquals("A1", lista.get(0).getCodigo());
        assertEquals("Sala 1", lista.get(0).getNombreSala());
    }

    @Test
    public void testActualizarEstadoOcupado() {
        Asiento asiento = new Asiento();
        asiento.setId(1L);
        asiento.setOcupado(false);

        when(asientoRepository.findById(1L)).thenReturn(Optional.of(asiento));
        when(asientoRepository.save(any(Asiento.class))).thenAnswer(invocation -> invocation.getArgument(0));

        AsientoResponseDTO response = asientoService.actualizarEstadoOcupado(1L, true);

        assertTrue(response.isOcupado());
    }
}
