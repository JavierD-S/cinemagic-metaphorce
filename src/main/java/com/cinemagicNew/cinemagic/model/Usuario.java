package com.cinemagicNew.cinemagic.model;

import jakarta.persistence.*;

/**
 * Modelo para representar un usuario en el sistema.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre completo o username del usuario
    private String nombre;

    // Correo electrónico
    private String email;

    // Contraseña (asegúrate de almacenar cifrada en implementación real)
    private String password;

    // Rol del usuario (ADMIN o USUARIO)
    @Enumerated(EnumType.STRING)
    private UsuarioRol rol;

    // Constructor vacío (requerido por JPA)
    public Usuario() {}

    // Constructor con todos los campos excepto id (para crear nuevo usuario)
    public Usuario(String nombre, String email, String password, UsuarioRol rol) {
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    // Constructor con todos los campos (incluyendo id)
    public Usuario(Long id, String nombre, String email, String password, UsuarioRol rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public UsuarioRol getRol() { return rol; }
    public void setRol(UsuarioRol rol) { this.rol = rol; }
}
