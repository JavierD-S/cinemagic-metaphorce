package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.TransaccionRequestDTO;
import com.cinemagicNew.cinemagic.dto.TransaccionResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.TransaccionMapper;
import com.cinemagicNew.cinemagic.model.Boleto;
import com.cinemagicNew.cinemagic.model.Transaccion;
import com.cinemagicNew.cinemagic.repository.BoletoRepository;
import com.cinemagicNew.cinemagic.repository.TransaccionRepository;
import com.cinemagicNew.cinemagic.service.TransaccionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransaccionServiceImpl implements TransaccionService {

    private final TransaccionRepository transaccionRepository;
    private final BoletoRepository boletoRepository;

    public TransaccionServiceImpl(TransaccionRepository transaccionRepository, BoletoRepository boletoRepository) {
        this.transaccionRepository = transaccionRepository;
        this.boletoRepository = boletoRepository;
    }

    @Override
    public TransaccionResponseDTO crearTransaccion(TransaccionRequestDTO dto) {
        Boleto boleto = boletoRepository.findById(dto.getBoletoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Boleto no encontrado"));

        Transaccion transaccion = new Transaccion();
        transaccion.setBoleto(boleto);
        transaccion.setNumeroTarjeta(dto.getNumeroTarjeta());
        transaccion.setTitular(dto.getTitular());
        transaccion.setNip(dto.getNip());
        transaccion.setFecha(LocalDateTime.now());

        return TransaccionMapper.toDTO(transaccionRepository.save(transaccion));
    }
}
