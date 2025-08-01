package com.cinemagicNew.cinemagic.service.impl;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import com.cinemagicNew.cinemagic.dto.BoletoRequestDTO;
import com.cinemagicNew.cinemagic.dto.BoletoResponseDTO;
import com.cinemagicNew.cinemagic.model.*;
import com.cinemagicNew.cinemagic.repository.*;
import com.cinemagicNew.cinemagic.service.impl.BoletoServiceImpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

public class BoletoServiceImplTestBoleto {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private AsientoRepository asientoRepository;

    @Mock
    private FuncionRepository funcionRepository;

    @Mock
    private BoletoRepository boletoRepository;

    @InjectMocks
    private BoletoServiceImpl boletoService;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCrearBoleto_Exito() {
        // Preparar datos
        BoletoRequestDTO dto = new BoletoRequestDTO();
        dto.setUsuarioId(1L);
        dto.setAsientoId(1L);
        dto.setFuncionId(1L);
        dto.setPrecio(150.0);

        Usuario usuario = new Usuario();
        usuario.setId(1L);

        Sala sala = new Sala();
        sala.setId(1L);

        Asiento asiento = new Asiento();
        asiento.setId(1L);
        asiento.setSala(sala);
        asiento.setOcupado(false);

        Pelicula pelicula = new Pelicula();
        pelicula.setTitulo("Prueba Pelicula");

        Funcion funcion = new Funcion();
        funcion.setId(1L);
        funcion.setSala(sala);
        funcion.setPelicula(pelicula);  // << Aquí estaba faltando
    }

}
