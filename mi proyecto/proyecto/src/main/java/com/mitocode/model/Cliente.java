package com.mitocode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "cliente")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String correo;

    // 🔐 Contraseña del cliente
    private String contraseña;

    // 🚫 ESTADO DEL CLIENTE
    private boolean bloqueado = false;

    private String codigoRecuperacion;
    private LocalDateTime expiracionCodigo;

    // 🔹 Relación 1:1 con Recordatorios
    @OneToOne(mappedBy = "cliente", cascade = CascadeType.ALL)
    @com.fasterxml.jackson.annotation.JsonManagedReference
    private Recordatorios recordatorios;

    // 🔹 Relación 1:N con Apuntes
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL)
    @JsonIgnoreProperties("cliente")
    private List<ApunteCliente> apuntes;


    // Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }


    // 🔐 Contraseña

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }


    // 🚫 BLOQUEADO

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }


    public Recordatorios getRecordatorios() {
        return recordatorios;
    }

    public void setRecordatorios(Recordatorios recordatorios) {
        this.recordatorios = recordatorios;
    }


    public List<ApunteCliente> getApuntes() {
        return apuntes;
    }

    public void setApuntes(List<ApunteCliente> apuntes) {
        this.apuntes = apuntes;
    }

    public String getCodigoRecuperacion() {
        return codigoRecuperacion;
    }

    public void setCodigoRecuperacion(String codigoRecuperacion) {
        this.codigoRecuperacion = codigoRecuperacion;
    }

    public LocalDateTime getExpiracionCodigo() {
        return expiracionCodigo;
    }

    public void setExpiracionCodigo(LocalDateTime expiracionCodigo) {
        this.expiracionCodigo = expiracionCodigo;
    }
}