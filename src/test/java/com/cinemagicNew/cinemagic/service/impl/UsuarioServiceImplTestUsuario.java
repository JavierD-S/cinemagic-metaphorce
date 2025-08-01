package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.UsuarioRequestDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.UsuarioMapper;
import com.cinemagicNew.cinemagic.model.Usuario;
import com.cinemagicNew.cinemagic.model.UsuarioRol;
import com.cinemagicNew.cinemagic.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceImplTestUsuario {

    private UsuarioRepository usuarioRepository;
    private UsuarioMapper usuarioMapper;
    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    public void setUp() {
        usuarioRepository = mock(UsuarioRepository.class);
        usuarioMapper = new UsuarioMapper(); // Puedes usar instancia real porque no tiene dependencias
        usuarioService = new UsuarioServiceImpl(usuarioRepository, usuarioMapper);
    }

    @Test
    public void testEsAdmin_UsuarioEsAdmin() {
        Usuario usuario = new Usuario(1L, "Carlos", "carlos@example.com", "12345", UsuarioRol.ADMIN);
        when(usuarioRepository.findById(1L)).thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.esAdmin(1L);

        assertTrue(resultado);
    }

    @Test
    public void testEsAdmin_UsuarioNoEsAdmin() {
        Usuario usuario = new Usuario(2L, "Ana", "ana@example.com", "12345", UsuarioRol.USUARIO);
        when(usuarioRepository.findById(2L)).thenReturn(Optional.of(usuario));

        boolean resultado = usuarioService.esAdmin(2L);

        assertFalse(resultado);
    }

    @Test
    public void testEsAdmin_UsuarioNoExiste() {
        when(usuarioRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNoEncontradoException exception = assertThrows(
                RecursoNoEncontradoException.class,
                () -> usuarioService.esAdmin(99L)
        );

        assertEquals("Usuario no encontrado con id: 99", exception.getMessage());
    }

    @Test
    public void testCrearUsuario() {
        UsuarioRequestDTO dto = new UsuarioRequestDTO("Carlos", "carlos@example.com", "12345", "USUARIO");
        Usuario usuario = usuarioMapper.toEntity(dto);
        Usuario usuarioGuardado = new Usuario(1L, "Carlos", "carlos@example.com", "12345", UsuarioRol.USUARIO);

        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuarioGuardado);

        var resultado = usuarioService.crearUsuario(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
        assertEquals("carlos@example.com", resultado.getEmail());
        assertEquals("USUARIO", resultado.getRol());
    }
}
