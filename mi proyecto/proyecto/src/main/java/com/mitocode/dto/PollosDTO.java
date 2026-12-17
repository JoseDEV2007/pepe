package com.mitocode.dto;

public class PollosDTO {

    private String placa;
    private String color;
    private String sexo;
    private String observaciones;

    private Integer idCamada;

    // Cliente al que pertenece
    private Long clienteId;

    // ==========================
    // GETTERS Y SETTERS
    // ==========================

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

    public Integer getIdCamada() {
        return idCamada;
    }

    public void setIdCamada(Integer idCamada) {
        this.idCamada = idCamada;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }
}