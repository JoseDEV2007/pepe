
        package com.mitocode.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(
        name = "plantel",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"cliente_id", "clave_estado"}
                )
        }
)
public class Plantel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ============================================================
    // CLIENTE
    // ============================================================

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;
    // ============================================================
    // CLAVE DEL ANIMAL
    // ============================================================

    @Column(name = "clave_estado", nullable = false, length = 100)
    private String claveEstado;

    // ============================================================
    // ESTADO
    // ============================================================

    @Column(nullable = false)
    private boolean activo = true;

    // ============================================================
    // CONSTRUCTORES
    // ============================================================

    public Plantel() {
    }

    public Plantel(
            Cliente cliente,
            String claveEstado,
            boolean activo) {

        this.cliente = cliente;
        this.claveEstado = claveEstado;
        this.activo = activo;
    }

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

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

    public String getClaveEstado() {
        return claveEstado;
    }

    public void setClaveEstado(String claveEstado) {
        this.claveEstado = claveEstado;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
