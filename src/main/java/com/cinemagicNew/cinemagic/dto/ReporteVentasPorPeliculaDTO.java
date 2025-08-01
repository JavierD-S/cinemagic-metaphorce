package com.cinemagicNew.cinemagic.dto;

// Muestra el total vendido por película
public class ReporteVentasPorPeliculaDTO {
    private String tituloPelicula;
    private Long totalBoletosVendidos;

    // Constructores
    public ReporteVentasPorPeliculaDTO() {
    }

    public ReporteVentasPorPeliculaDTO(String tituloPelicula, Long totalBoletosVendidos) {
        this.tituloPelicula = tituloPelicula;
        this.totalBoletosVendidos = totalBoletosVendidos;
    }

    // Getters y Setters
    public String getTituloPelicula() {
        return tituloPelicula;
    }

    public void setTituloPelicula(String tituloPelicula) {
        this.tituloPelicula = tituloPelicula;
    }

    public Long getTotalBoletosVendidos() {
        return totalBoletosVendidos;
    }

    public void setTotalBoletosVendidos(Long totalBoletosVendidos) {
        this.totalBoletosVendidos = totalBoletosVendidos;
    }
}
