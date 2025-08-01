package com.cinemagicNew.cinemagic.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

/**
 * Modelo para representar un asiento dentro de una sala.
 */
@Entity
@Table(name = "asientos")
public class Asiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo; // Ejemplo: "A1", "B2"
    private String fila;   // Ejemplo: "A", "B"
    private int numero;    // Ejemplo: 1, 2, 3
    private boolean ocupado; // Si el asiento está ocupado o no

    // Relación con la sala a la que pertenece el asiento
    @ManyToOne
    @JoinColumn(name = "sala_id")
    @JsonBackReference
    private Sala sala;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getFila() { return fila; }
    public void setFila(String fila) { this.fila = fila; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public boolean isOcupado() { return ocupado; }
    public void setOcupado(boolean ocupado) { this.ocupado = ocupado; }

    public Sala getSala() { return sala; }
    public void setSala(Sala sala) { this.sala = sala; }
}
