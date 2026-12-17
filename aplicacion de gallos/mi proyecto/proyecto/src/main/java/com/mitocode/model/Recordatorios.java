package com.mitocode.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "recordatorios")
public class Recordatorios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔹 Relación hacia Cliente
    @OneToOne
    @JoinColumn(name = "cliente_id", referencedColumnName = "id")
    @com.fasterxml.jackson.annotation.JsonBackReference
    private Cliente cliente;

    // 🔹 Intervalos configurados por el cliente
    private int intervaloLimpiezaMeses;

    private int intervaloDesparasitacionMeses;

    // 🔹 Fechas iniciales seleccionadas por el cliente
    private LocalDate fechaInicioLimpieza;

    private LocalDate fechaInicioDesparasitacion;


    // ============================
    // GETTERS Y SETTERS
    // ============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public int getIntervaloLimpiezaMeses() {
        return intervaloLimpiezaMeses;
    }

    public void setIntervaloLimpiezaMeses(int intervaloLimpiezaMeses) {
        this.intervaloLimpiezaMeses = intervaloLimpiezaMeses;
    }


    public int getIntervaloDesparasitacionMeses() {
        return intervaloDesparasitacionMeses;
    }

    public void setIntervaloDesparasitacionMeses(
            int intervaloDesparasitacionMeses) {

        this.intervaloDesparasitacionMeses =
                intervaloDesparasitacionMeses;
    }


    public LocalDate getFechaInicioLimpieza() {
        return fechaInicioLimpieza;
    }

    public void setFechaInicioLimpieza(
            LocalDate fechaInicioLimpieza) {

        this.fechaInicioLimpieza =
                fechaInicioLimpieza;
    }


    public LocalDate getFechaInicioDesparasitacion() {
        return fechaInicioDesparasitacion;
    }

    public void setFechaInicioDesparasitacion(
            LocalDate fechaInicioDesparasitacion) {

        this.fechaInicioDesparasitacion =
                fechaInicioDesparasitacion;
    }
}