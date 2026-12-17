package com.mitocode.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "camadas")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Camadas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_camada")
    private Integer idCamada;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "nombre_lote", nullable = false)
    private String nombreLote;


    // ============================================================
    // CLIENTE
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    @JsonIgnore
    private Cliente cliente;


    // ============================================================
    // MADRILLA
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placa_madrilla", nullable = false)
    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler",
            "cliente"
    })
    private Madrilla madrilla;


    // ============================================================
    // PADRILLO
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "placa_padrillo", nullable = false)
    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler",
            "cliente"
    })
    private Padrillo padrillo;


    // ============================================================
    // POLLOS
    // ============================================================

    @OneToMany(
            mappedBy = "camada",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<Pollos> pollos = new ArrayList<>();


    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public Integer getIdCamada() {
        return idCamada;
    }

    public void setIdCamada(Integer idCamada) {
        this.idCamada = idCamada;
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


    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public Madrilla getMadrilla() {
        return madrilla;
    }

    public void setMadrilla(Madrilla madrilla) {
        this.madrilla = madrilla;
    }


    public Padrillo getPadrillo() {
        return padrillo;
    }

    public void setPadrillo(Padrillo padrillo) {
        this.padrillo = padrillo;
    }


    public List<Pollos> getPollos() {
        return pollos;
    }

    public void setPollos(List<Pollos> pollos) {

        this.pollos.clear();

        if (pollos != null) {

            for (Pollos pollo : pollos) {

                pollo.setCamada(this);

                this.pollos.add(pollo);
            }
        }
    }
}