package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.ResenaRequestDTO;
import com.cinemagicNew.cinemagic.dto.ResenaResponseDTO;
import com.cinemagicNew.cinemagic.model.Pelicula;
import com.cinemagicNew.cinemagic.model.Resena;
import com.cinemagicNew.cinemagic.model.Usuario;
import org.springframework.stereotype.Component;

@Component
public class ResenaMapper {

    public Resena toEntity(ResenaRequestDTO dto, Usuario usuario, Pelicula pelicula) {
        Resena resena = new Resena();
        resena.setComentario(dto.getComentario());
        resena.setCalificacion(dto.getCalificacion());
        resena.setUsuario(usuario);
        resena.setPelicula(pelicula);
        return resena;
    }

    public ResenaResponseDTO toDTO(Resena resena) {
        ResenaResponseDTO dto = new ResenaResponseDTO();
        dto.setId(resena.getId());
        dto.setComentario(resena.getComentario());
        dto.setCalificacion(resena.getCalificacion());
        dto.setUsuarioId(resena.getUsuario().getId());
        dto.setNombreUsuario(resena.getUsuario().getNombre());
        dto.setPeliculaId(resena.getPelicula().getId());
        dto.setTituloPelicula(resena.getPelicula().getTitulo());
        return dto;
    }

    public void actualizarEntidad(Resena resena, ResenaRequestDTO dto, Usuario usuario, Pelicula pelicula) {
        resena.setComentario(dto.getComentario());
        resena.setCalificacion(dto.getCalificacion());
        resena.setUsuario(usuario);
        resena.setPelicula(pelicula);
    }
}
