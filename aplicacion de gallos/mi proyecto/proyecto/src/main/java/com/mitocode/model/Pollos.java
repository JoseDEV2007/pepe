
        package com.mitocode.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "pollos")
public class Pollos {

    @Id
    @Column(length = 20)
    private String placa;

    private String color;
    private String sexo;
    private String observaciones;


    // ============================================================
    // CLIENTE
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    @JsonIgnore
    private Cliente cliente;


    // ============================================================
    // CAMADA
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_camada", nullable = false)
    @JsonBackReference
    private Camadas camada;


    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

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


    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public Camadas getCamada() {
        return camada;
    }

    public void setCamada(Camadas camada) {
        this.camada = camada;
    }
}
