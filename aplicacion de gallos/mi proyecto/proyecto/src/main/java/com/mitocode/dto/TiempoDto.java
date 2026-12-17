package com.mitocode.dto;

public class TiempoDto {

    private Double valor;    // el tiempo medido
    private String etiqueta; // opcional: "tiempo1", "tiempo2", etc.

    // Getters y Setters
    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }
}
