package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.SalaRequestDTO;
import com.cinemagicNew.cinemagic.dto.SalaResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.SalaMapper;
import com.cinemagicNew.cinemagic.model.Asiento;
import com.cinemagicNew.cinemagic.model.Sala;
import com.cinemagicNew.cinemagic.repository.AsientoRepository;
import com.cinemagicNew.cinemagic.repository.SalaRepository;
import com.cinemagicNew.cinemagic.service.SalaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SalaServiceImpl implements SalaService {

    private final SalaRepository salaRepository;
    private final SalaMapper salaMapper;
    private final AsientoRepository asientoRepository;

    public SalaServiceImpl(SalaRepository salaRepository, SalaMapper salaMapper, AsientoRepository asientoRepository) {
        this.salaRepository = salaRepository;
        this.salaMapper = salaMapper;
        this.asientoRepository = asientoRepository;
    }

    @Override
    @Transactional
    public SalaResponseDTO crearSala(SalaRequestDTO dto) {
        // Validar que los datos no sean inválidos
        if (dto.getCapacidad() <= 0 || dto.getAsientosPorFila() <= 0) {
            throw new IllegalArgumentException("Capacidad y asientos por fila deben ser mayores que cero.");
        }

        // Convertir DTO a entidad y guardar sala
        Sala sala = salaMapper.toEntity(dto);
        sala = salaRepository.save(sala); // Guardamos primero para tener un ID

        // Crear automáticamente los asientos
        List<Asiento> asientos = generarAsientos(sala, dto.getCapacidad(), dto.getAsientosPorFila());
        asientoRepository.saveAll(asientos); // Guardamos los asientos en la BD

        // Asociar los asientos a la sala
        sala.setAsientos(asientos);
        sala = salaRepository.save(sala); // Actualizamos la sala con los asientos

        // Devolver DTO con todos los datos
        return salaMapper.toDTO(sala);
    }

    // Método para generar los asientos automáticos
    private List<Asiento> generarAsientos(Sala sala, int capacidad, int asientosPorFila) {
        List<Asiento> asientos = new ArrayList<>();
        int filas = (int) Math.ceil((double) capacidad / asientosPorFila);

        for (int fila = 0; fila < filas; fila++) {
            char letraFila = (char) ('A' + fila); // Fila A, B, C, etc.

            for (int num = 1; num <= asientosPorFila; num++) {
                int numeroAsiento = fila * asientosPorFila + num;
                if (numeroAsiento > capacidad) break;

                Asiento asiento = new Asiento();
                asiento.setCodigo(letraFila + "-" + num); // Ej: A-1, A-2...
                asiento.setFila(String.valueOf(letraFila));
                asiento.setNumero(num);
                asiento.setSala(sala); // Relación con sala

                asientos.add(asiento);
            }
        }

        return asientos;
    }

    @Override
    public List<SalaResponseDTO> listarSalas() {
        List<Sala> salas = salaRepository.findAll();
        List<SalaResponseDTO> dtos = new ArrayList<>();

        for (Sala sala : salas) {
            dtos.add(salaMapper.toDTO(sala));
        }

        return dtos;
    }

    @Override
    public SalaResponseDTO obtenerSalaPorId(Long id) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Sala no encontrada con id: " + id));
        return salaMapper.toDTO(sala);
    }

    @Override
    public SalaResponseDTO actualizarSala(Long id, SalaRequestDTO dto) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Sala no encontrada con id: " + id));

        salaMapper.actualizarEntidad(sala, dto);
        sala = salaRepository.save(sala);

        return salaMapper.toDTO(sala);
    }

    @Override
    public void eliminarSala(Long id) {
        Sala sala = salaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Sala no encontrada con id: " + id));
        salaRepository.delete(sala);
    }
}
