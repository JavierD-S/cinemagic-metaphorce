package com.cinemagicNew.cinemagic.dto;

// Muestra el total vendido por sala
public class ReporteVentasPorSalaDTO {
    private String nombreSala;
    private Long totalBoletosVendidos;

    public ReporteVentasPorSalaDTO() {
    }

    public ReporteVentasPorSalaDTO(String nombreSala, Long totalBoletosVendidos) {
        this.nombreSala = nombreSala;
        this.totalBoletosVendidos = totalBoletosVendidos;
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }

    public Long getTotalBoletosVendidos() {
        return totalBoletosVendidos;
    }

    public void setTotalBoletosVendidos(Long totalBoletosVendidos) {
        this.totalBoletosVendidos = totalBoletosVendidos;
    }
}
