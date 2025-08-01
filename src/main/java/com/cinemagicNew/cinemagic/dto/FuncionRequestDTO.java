package com.cinemagicNew.cinemagic.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class FuncionRequestDTO {

    @NotNull(message = "El id de la película es obligatorio")
    private Long pelicula;

    @NotNull(message = "El id de la sala es obligatorio")
    private Long sala;

    @NotNull(message = "La fecha y hora son obligatorias")
    @Future(message = "La fecha y hora deben ser futuras")
    private LocalDateTime fechaHora;

    // Getters y Setters
    public Long getPelicula() {
        return pelicula;
    }
    public void setPelicula(Long pelicula) {
        this.pelicula = pelicula;
    }

    public Long getSala() {
        return sala;
    }
    public void setSala(Long sala) {
        this.sala = sala;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
}
