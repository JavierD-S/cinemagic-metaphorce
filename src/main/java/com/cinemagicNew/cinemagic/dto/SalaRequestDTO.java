package com.cinemagicNew.cinemagic.dto;

public class SalaRequestDTO {

    private String nombre;
    private String nivel; // Ejemplo: "VIP", se convertirá a enum en mapper/service
    private int capacidad;
    private int asientosPorFila; // Nuevo para filas automáticas

    // Getters y setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public int getAsientosPorFila() { return asientosPorFila; }
    public void setAsientosPorFila(int asientosPorFila) { this.asientosPorFila = asientosPorFila; }
}
