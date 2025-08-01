package com.cinemagicNew.cinemagic.dto;

import java.time.LocalDateTime;

public class FuncionResponseDTO {

    private Long id;

    private Long peliculaId;
    private String peliculaTitulo;

    private Long salaId;
    private String salaNombre;

    private LocalDateTime fechaHora;

    private String tipoSala;

    // Getters y setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public Long getPeliculaId() {
        return peliculaId;
    }
    public void setPeliculaId(Long peliculaId) {
        this.peliculaId = peliculaId;
    }

    public String getPeliculaTitulo() {
        return peliculaTitulo;
    }
    public void setPeliculaTitulo(String peliculaTitulo) {
        this.peliculaTitulo = peliculaTitulo;
    }

    public Long getSalaId() {
        return salaId;
    }
    public void setSalaId(Long salaId) {
        this.salaId = salaId;
    }

    public String getSalaNombre() {
        return salaNombre;
    }
    public void setSalaNombre(String salaNombre) {
        this.salaNombre = salaNombre;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }
    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipoSala() {
        return tipoSala;
    }
    public void setTipoSala(String tipoSala) {
        this.tipoSala = tipoSala;
    }
}
