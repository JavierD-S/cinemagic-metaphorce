package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.AsientoRequestDTO;
import com.cinemagicNew.cinemagic.dto.AsientoResponseDTO;
import com.cinemagicNew.cinemagic.mapper.AsientoMapper;
import com.cinemagicNew.cinemagic.model.Asiento;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.repository.AsientoRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import com.cinemagicNew.cinemagic.service.AsientoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AsientoServiceImpl implements AsientoService {

    private final AsientoRepository asientoRepository;
    private final SalaRepository salaRepository;
    private final AsientoMapper asientoMapper;

    public AsientoServiceImpl(AsientoRepository asientoRepository, SalaRepository salaRepository, AsientoMapper asientoMapper) {
        this.asientoRepository = asientoRepository;
        this.salaRepository = salaRepository;
        this.asientoMapper = asientoMapper;
    }

    @Override
    public AsientoResponseDTO crearAsiento(AsientoRequestDTO dto) {
        Sala sala = salaRepository.findById(dto.getSalaId())
                .orElseThrow(() -> new RuntimeException("Sala no encontrada"));

        Asiento asiento = asientoMapper.toEntity(dto);
        asiento.setSala(sala);
        asiento.setCodigo(dto.getFila() + dto.getNumero());

        Asiento guardado = asientoRepository.save(asiento);

        return asientoMapper.toDTO(guardado);
    }

    @Override
    public List<AsientoResponseDTO> listarAsientos() {
        List<Asiento> asientos = asientoRepository.findAll();
        List<AsientoResponseDTO> lista = new ArrayList<>();
        for (Asiento asiento : asientos) {
            lista.add(asientoMapper.toDTO(asiento));
        }
        return lista;
    }

    @Override
    public List<AsientoResponseDTO> listarAsientosPorSala(Long salaId) {
        List<Asiento> asientos = asientoRepository.findBySalaId(salaId);
        List<AsientoResponseDTO> lista = new ArrayList<>();
        for (Asiento asiento : asientos) {
            lista.add(asientoMapper.toDTO(asiento));
        }
        return lista;
    }

    @Override
    public AsientoResponseDTO actualizarEstadoOcupado(Long asientoId, boolean ocupado) {
        Asiento asiento = asientoRepository.findById(asientoId)
                .orElseThrow(() -> new RuntimeException("Asiento no encontrado"));

        asiento.setOcupado(ocupado);
        Asiento actualizado = asientoRepository.save(asiento);

        return asientoMapper.toDTO(actualizado);
    }

    @Override
    public AsientoResponseDTO obtenerAsientoPorId(Long asientoId) {
        Asiento asiento = asientoRepository.findById(asientoId)
                .orElseThrow(() -> new RuntimeException("Asiento no encontrado"));
        return asientoMapper.toDTO(asiento);
    }
}
