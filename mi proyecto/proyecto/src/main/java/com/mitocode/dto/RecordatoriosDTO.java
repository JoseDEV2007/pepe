package com.mitocode.dto;

import java.time.LocalDate;
import java.util.List;

public class RecordatoriosDTO {

    private int intervaloLimpiezaMeses;
    private int intervaloDesparasitacionMeses;

    // 🔹 Fecha que selecciona el usuario
    private LocalDate fechaInicioLimpieza;
    private LocalDate fechaInicioDesparasitacion;

    // 🔹 Próximas fechas calculadas
    private List<LocalDate> proximasFechasLimpieza;
    private List<LocalDate> proximasFechasDesparasitacion;


    // ============================================================
    // INTERVALO LIMPIEZA
    // ============================================================

    public int getIntervaloLimpiezaMeses() {
        return intervaloLimpiezaMeses;
    }

    public void setIntervaloLimpiezaMeses(int intervaloLimpiezaMeses) {
        this.intervaloLimpiezaMeses = intervaloLimpiezaMeses;
    }


    // ============================================================
    // INTERVALO DESPARASITACIÓN
    // ============================================================

    public int getIntervaloDesparasitacionMeses() {
        return intervaloDesparasitacionMeses;
    }

    public void setIntervaloDesparasitacionMeses(
            int intervaloDesparasitacionMeses) {

        this.intervaloDesparasitacionMeses =
                intervaloDesparasitacionMeses;
    }


    // ============================================================
    // FECHA INICIO LIMPIEZA
    // ============================================================

    public LocalDate getFechaInicioLimpieza() {
        return fechaInicioLimpieza;
    }

    public void setFechaInicioLimpieza(
            LocalDate fechaInicioLimpieza) {

        this.fechaInicioLimpieza =
                fechaInicioLimpieza;
    }


    // ============================================================
    // FECHA INICIO DESPARASITACIÓN
    // ============================================================

    public LocalDate getFechaInicioDesparasitacion() {
        return fechaInicioDesparasitacion;
    }

    public void setFechaInicioDesparasitacion(
            LocalDate fechaInicioDesparasitacion) {

        this.fechaInicioDesparasitacion =
                fechaInicioDesparasitacion;
    }


    // ============================================================
    // PRÓXIMAS FECHAS DE LIMPIEZA
    // ============================================================

    public List<LocalDate> getProximasFechasLimpieza() {
        return proximasFechasLimpieza;
    }

    public void setProximasFechasLimpieza(
            List<LocalDate> proximasFechasLimpieza) {

        this.proximasFechasLimpieza =
                proximasFechasLimpieza;
    }


    // ============================================================
    // PRÓXIMAS FECHAS DE DESPARASITACIÓN
    // ============================================================

    public List<LocalDate> getProximasFechasDesparasitacion() {
        return proximasFechasDesparasitacion;
    }

    public void setProximasFechasDesparasitacion(
            List<LocalDate> proximasFechasDesparasitacion) {

        this.proximasFechasDesparasitacion =
                proximasFechasDesparasitacion;
    }
}