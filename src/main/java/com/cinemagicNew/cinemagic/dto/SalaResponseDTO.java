package com.cinemagicNew.cinemagic.dto;

import java.util.List;

// Este DTO se usa para enviar la información de la sala al cliente
public class SalaResponseDTO {

    private Long id;               // ID de la sala
    private String nombre;         // Nombre de la sala
    private String nivel;          // Nivel: Tradicional, VIP, 3D
    private int capacidad;         // Capacidad total de la sala
    private List<String> asientos; // Lista de nombres de asientos, por ejemplo: "A-1", "A-2", etc.

    // Getters y setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public List<String> getAsientos() {
        return asientos;
    }

    public void setAsientos(List<String> asientos) {
        this.asientos = asientos;
    }
}
