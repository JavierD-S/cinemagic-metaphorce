package com.cinemagicNew.cinemagic.dto;

public class VentaResumenDTO {
    private String tituloPelicula;
    private Long cantidadBoletosVendidos;
    private Double ingresoTotal;

    // Constructor requerido para el mapeo desde el @Query
    public VentaResumenDTO(String tituloPelicula, Long cantidadBoletosVendidos, Double ingresoTotal) {
        this.tituloPelicula = tituloPelicula;
        this.cantidadBoletosVendidos = cantidadBoletosVendidos;
        this.ingresoTotal = ingresoTotal;
    }

    // Getters y setters
    public String getTituloPelicula() { return tituloPelicula; }
    public void setTituloPelicula(String tituloPelicula) { this.tituloPelicula = tituloPelicula; }

    public Long getCantidadBoletosVendidos() { return cantidadBoletosVendidos; }
    public void setCantidadBoletosVendidos(Long cantidadBoletosVendidos) { this.cantidadBoletosVendidos = cantidadBoletosVendidos; }

    public Double getIngresoTotal() { return ingresoTotal; }
    public void setIngresoTotal(Double ingresoTotal) { this.ingresoTotal = ingresoTotal; }
}
