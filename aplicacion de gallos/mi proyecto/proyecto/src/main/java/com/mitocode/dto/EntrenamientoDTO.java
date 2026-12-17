package com.mitocode.dto;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EntrenamientoDTO {

    private Long id;

    private Long clienteId;

    private String placa;

    private String color;

    private String observaciones;

    private String resultado;

    private LocalDate fecha;

    private String sexo;

    private Integer edadMeses;

    private CamadasDTO camada;

    private List<TiempoDto> tiempos = new ArrayList<>();

    // ============================================================
    // ID
    // ============================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // ============================================================
    // CLIENTE
    // ============================================================

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    // ============================================================
    // PLACA
    // ============================================================

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    // ============================================================
    // COLOR
    // ============================================================

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    // ============================================================
    // OBSERVACIONES
    // ============================================================

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    // ============================================================
    // RESULTADO
    // ============================================================

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    // ============================================================
    // FECHA
    // ============================================================

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    // ============================================================
    // SEXO
    // ============================================================

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    // ============================================================
    // EDAD
    // ============================================================

    public Integer getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(Integer edadMeses) {
        this.edadMeses = edadMeses;
    }

    // ============================================================
    // CAMADA
    // ============================================================

    public CamadasDTO getCamada() {
        return camada;
    }

    public void setCamada(CamadasDTO camada) {
        this.camada = camada;
    }

    // ============================================================
    // TIEMPOS
    // ============================================================

    public List<TiempoDto> getTiempos() {
        return tiempos;
    }

    public void setTiempos(List<TiempoDto> tiempos) {
        this.tiempos = tiempos != null
                ? tiempos
                : new ArrayList<>();
    }
}