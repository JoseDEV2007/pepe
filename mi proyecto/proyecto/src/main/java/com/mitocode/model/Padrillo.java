package com.mitocode.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "Padrillo")
public class Padrillo {

    @Id
    // La placa será la clave primaria
    private Integer placa;

    @NotNull(message = "El color es obligatorio")
    @Size(max = 50, message = "El color no puede superar los 50 caracteres")
    private String color;

    // Aquí puedes guardar la ruta de la foto
    private String fotoUrl;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    // ============================================================
    // CLIENTE AL QUE PERTENECE
    // ============================================================

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;


    // ============================================================
    // CONSTRUCTORES
    // ============================================================

    public Padrillo() {
    }

    public Padrillo(Integer placa, String color, String fotoUrl,
                    LocalDate fechaNacimiento, Cliente cliente) {

        this.placa = placa;
        this.color = color;
        this.fotoUrl = fotoUrl;
        this.fechaNacimiento = fechaNacimiento;
        this.cliente = cliente;
    }


    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public Integer getPlaca() {
        return placa;
    }

    public void setPlaca(Integer placa) {
        this.placa = placa;
    }


    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }


    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }


    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
}