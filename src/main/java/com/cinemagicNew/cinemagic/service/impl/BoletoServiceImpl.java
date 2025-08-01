package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.BoletoRequestDTO;
import com.cinemagicNew.cinemagic.dto.BoletoResponseDTO;
import com.cinemagicNew.cinemagic.model.*;
import com.cinemagicNew.cinemagic.repository.*;
import com.cinemagicNew.cinemagic.service.BoletoService;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.*;

import static com.cinemagicNew.cinemagic.model.SalaTipo.*;

/**
 * Implementación del servicio para manejo de boletos.
 */
@Service
public class BoletoServiceImpl implements BoletoService {

    private final BoletoRepository boletoRepository;
    private final UsuarioRepository usuarioRepository;
    private final AsientoRepository asientoRepository;
    private final FuncionRepository funcionRepository;

    public BoletoServiceImpl(BoletoRepository boletoRepository,
                             UsuarioRepository usuarioRepository,
                             AsientoRepository asientoRepository,
                             FuncionRepository funcionRepository) {
        this.boletoRepository = boletoRepository;
        this.usuarioRepository = usuarioRepository;
        this.asientoRepository = asientoRepository;
        this.funcionRepository = funcionRepository;
    }

    @Override
    public BoletoResponseDTO crearBoleto(BoletoRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        Asiento asiento = asientoRepository.findById(dto.getAsientoId())
                .orElseThrow(() -> new RuntimeException("Asiento no encontrado"));

        Funcion funcion = funcionRepository.findById(dto.getFuncionId())
                .orElseThrow(() -> new RuntimeException("Función no encontrada"));

        if (!asiento.getSala().getId().equals(funcion.getSala().getId())) {
            throw new RuntimeException("El asiento no pertenece a la sala de la función");
        }

        if (asiento.isOcupado()) {
            throw new RuntimeException("El asiento ya está ocupado");
        }

        // Calcular el precio según el tipo de sala
        SalaTipo nivel = funcion.getSala().getNivel();
        double precioCalculado;

        switch (nivel) {
            case VIP -> precioCalculado = 150.0;
            case TRES_D -> precioCalculado = 130.0;
            case TRADICIONAL -> precioCalculado = 100.0;
            default -> throw new RuntimeException("Tipo de sala desconocido");
        }

        // Crear el boleto
        Boleto boleto = new Boleto();
        boleto.setUsuario(usuario);
        boleto.setAsiento(asiento);
        boleto.setFuncion(funcion);
        boleto.setPrecio(precioCalculado); // Se asigna el precio calculado

        Boleto guardado = boletoRepository.save(boleto);

        asiento.setOcupado(true);
        asientoRepository.save(asiento);

        return mapToResponseDTO(guardado);
    }

    @Override
    public List<BoletoResponseDTO> listarBoletos() {
        List<Boleto> boletos = boletoRepository.findAll();
        List<BoletoResponseDTO> lista = new ArrayList<>();
        for (Boleto b : boletos) {
            lista.add(mapToResponseDTO(b));
        }
        return lista;
    }

    @Override
    public List<BoletoResponseDTO> listarBoletosPorUsuario(Long usuarioId) {
        List<Boleto> boletos = boletoRepository.findByUsuarioId(usuarioId);
        List<BoletoResponseDTO> lista = new ArrayList<>();
        for (Boleto b : boletos) {
            lista.add(mapToResponseDTO(b));
        }
        return lista;
    }

    @Override
    public List<BoletoResponseDTO> listarBoletosPorFuncion(Long funcionId) {
        List<Boleto> boletos = boletoRepository.findByFuncionId(funcionId);
        List<BoletoResponseDTO> lista = new ArrayList<>();
        for (Boleto b : boletos) {
            lista.add(mapToResponseDTO(b));
        }
        return lista;
    }

    @Override
    public Map<String, Long> obtenerVentasPorPelicula() {
        List<Boleto> boletos = boletoRepository.findAll();
        Map<String, Long> ventas = new HashMap<>();

        for (Boleto b : boletos) {
            String titulo = b.getFuncion().getPelicula().getTitulo();
            ventas.put(titulo, ventas.getOrDefault(titulo, 0L) + 1);
        }

        return ventas;
    }

    @Override
    public Map<String, Long> obtenerVentasPorSala() {
        List<Boleto> boletos = boletoRepository.findAll();
        Map<String, Long> ventas = new HashMap<>();

        for (Boleto b : boletos) {
            String sala = b.getFuncion().getSala().getNombre();
            ventas.put(sala, ventas.getOrDefault(sala, 0L) + 1);
        }

        return ventas;
    }

    private BoletoResponseDTO mapToResponseDTO(Boleto boleto) {
        BoletoResponseDTO dto = new BoletoResponseDTO();
        dto.setId(boleto.getId());
        dto.setPrecio(boleto.getPrecio());

        Usuario usuario = boleto.getUsuario();
        dto.setUsuarioId(usuario.getId());
        dto.setNombreUsuario(usuario.getNombre());

        Asiento asiento = boleto.getAsiento();
        dto.setAsientoId(asiento.getId());
        dto.setCodigoAsiento(asiento.getCodigo());

        Funcion funcion = boleto.getFuncion();
        dto.setFuncionId(funcion.getId());
        dto.setPeliculaTitulo(funcion.getPelicula().getTitulo());
        dto.setSalaNombre(funcion.getSala().getNombre());

        dto.setTipoSala(funcion.getSala().getNivel() != null ? funcion.getSala().getNivel().name() : null);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        dto.setFechaHoraFuncion(funcion.getFechaHora().format(formatter));

        return dto;
    }
}
