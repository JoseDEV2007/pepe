package com.mitocode.dto;

import java.time.LocalDate;

public class CamadasDTO {

    private Integer idCamada;

    private String placa;        // placa única del pollo
    private String color;        // color del pollo
    private String sexo;         // macho o hembra
    private String observaciones;

    private LocalDate fechaNacimiento;

    private String nombreLote;

    private String placaMadrilla; // placa de la madre
    private String placaPadrillo; // placa del padre

    // 🔹 CLIENTE
    private Long clienteId;


    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public Integer getIdCamada() {
        return idCamada;
    }

    public void setIdCamada(Integer idCamada) {
        this.idCamada = idCamada;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNombreLote() {
        return nombreLote;
    }

    public void setNombreLote(String nombreLote) {
        this.nombreLote = nombreLote;
    }

    public String getPlacaMadrilla() {
        return placaMadrilla;
    }

    public void setPlacaMadrilla(String placaMadrilla) {
        this.placaMadrilla = placaMadrilla;
    }

    public String getPlacaPadrillo() {
        return placaPadrillo;
    }

    public void setPlacaPadrillo(String placaPadrillo) {
        this.placaPadrillo = placaPadrillo;
    }

    // ============================================================
    // 🔹 CLIENTE
    // ============================================================

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
}