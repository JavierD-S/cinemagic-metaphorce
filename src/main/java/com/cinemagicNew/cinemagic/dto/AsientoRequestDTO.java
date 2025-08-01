package com.cinemagicNew.cinemagic.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * DTO para crear o actualizar un asiento.
 */
public class AsientoRequestDTO {

    @NotBlank(message = "La fila no puede estar vacía")
    private String fila;

    @Min(value = 1, message = "El número debe ser mayor a cero")
    private int numero;

    private boolean ocupado;

    private Long salaId; // Para relacionar el asiento con la sala

    public AsientoRequestDTO() {}

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public Long getSalaId() {
        return salaId;
    }

    public void setSalaId(Long salaId) {
        this.salaId = salaId;
    }
}
