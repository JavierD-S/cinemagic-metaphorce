package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.FuncionRequestDTO;
import com.cinemagicNew.cinemagic.dto.FuncionResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.FuncionMapper;
import com.cinemagicNew.cinemagic.model.Funcion;
import com.cinemagicNew.cinemagic.repository.FuncionRepository;
import com.cinemagicNew.cinemagic.repository.BoletoRepository;
import com.cinemagicNew.cinemagic.service.FuncionService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class FuncionServiceImpl implements FuncionService {

    private final FuncionRepository funcionRepository;
    private final FuncionMapper funcionMapper;
    private final BoletoRepository boletoRepository;

    public FuncionServiceImpl(FuncionRepository funcionRepository,
                              FuncionMapper funcionMapper,
                              BoletoRepository boletoRepository) {
        this.funcionRepository = funcionRepository;
        this.funcionMapper = funcionMapper;
        this.boletoRepository = boletoRepository;
    }

    @Override
    public FuncionResponseDTO crearFuncion(FuncionRequestDTO dto) {
        // Aquí puedes agregar validaciones adicionales si quieres
        Funcion funcion = funcionMapper.toEntity(dto);
        Funcion funcionGuardada = funcionRepository.save(funcion);
        return funcionMapper.toDto(funcionGuardada);
    }

    @Override
    public List<FuncionResponseDTO> listarFunciones() {
        return funcionRepository.findAll()
                .stream()
                .map(funcionMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public FuncionResponseDTO obtenerFuncionPorId(Long id) {
        Funcion funcion = funcionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Función no encontrada con id: " + id));
        return funcionMapper.toDto(funcion);
    }

    @Override
    public FuncionResponseDTO actualizarFuncion(Long id, FuncionRequestDTO dto) {
        Funcion funcionExistente = funcionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Función no encontrada con id: " + id));
        funcionMapper.actualizarEntidad(funcionExistente, dto);
        Funcion funcionActualizada = funcionRepository.save(funcionExistente);
        return funcionMapper.toDto(funcionActualizada);
    }

    @Override
    public void eliminarFuncion(Long id) {
        if (!funcionRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Función no encontrada con id: " + id);
        }
        // Verificar que no haya boletos vendidos para esta función
        boolean tieneBoletos = !boletoRepository.findByFuncionId(id).isEmpty();
        if (tieneBoletos) {
            throw new IllegalStateException("No se puede eliminar la función porque tiene boletos vendidos.");
        }
        funcionRepository.deleteById(id);
    }

    @Override
    public List<String> obtenerResumenBoletosPorFuncion(Long funcionId) {
        return boletoRepository.findByFuncionId(funcionId).stream()
                .map(b -> "Boleto #" + b.getId() + " - Usuario: " + b.getUsuario().getNombre())
                .collect(Collectors.toList());
    }
}
