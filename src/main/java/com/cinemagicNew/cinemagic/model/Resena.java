package com.cinemagicNew.cinemagic.model;

import jakarta.persistence.*;

/**
 * Modelo que representa una reseña de película hecha por un usuario.
 */
@Entity
@Table(name = "resenas")
public class Resena {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Comentario o texto de la reseña
    private String comentario;

    // Calificación numérica (por ejemplo, 1 a 5)
    private int calificacion;

    // Usuario que hizo la reseña
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Película a la que se refiere la reseña
    @ManyToOne
    @JoinColumn(name = "pelicula_id")
    private Pelicula pelicula;

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getComentario() { return comentario; }
    public void setComentario(String comentario) { this.comentario = comentario; }

    public int getCalificacion() { return calificacion; }
    public void setCalificacion(int calificacion) { this.calificacion = calificacion; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Pelicula getPelicula() { return pelicula; }
    public void setPelicula(Pelicula pelicula) { this.pelicula = pelicula; }
}
