package com.mitocode.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "entrenamientos")
@JsonIgnoreProperties({
        "hibernateLazyInitializer",
        "handler"
})
public class Entrenamiento {

    // ============================================================
    // ID
    // ============================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    // ============================================================
    // DATOS DEL ENTRENAMIENTO
    // ============================================================

    @Column(nullable = false)
    private String placa;

    private String color;

    private String observaciones;

    private String resultado;

    private LocalDate fecha;

    private String sexo;

    private Integer edadMeses;


    // ============================================================
    // CLIENTE
    // OBLIGATORIO
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "cliente_id",
            nullable = false
    )
    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler",
            "entrenamientos"
    })
    private Cliente cliente;


    // ============================================================
    // CAMADA
    // OPCIONAL
    //
    // Puede ser NULL.
    //
    // Ejemplo:
    // gallo de mi camada -> camada = 5
    // gallo regalado      -> camada = NULL
    // gallo comprado      -> camada = NULL
    // ============================================================

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(
            name = "id_camada",
            nullable = true
    )
    @JsonIgnoreProperties({
            "hibernateLazyInitializer",
            "handler",
            "cliente",
            "pollos",
            "madrilla",
            "padrillo"
    })
    private Camadas camada;


    // ============================================================
    // TIEMPOS
    // ============================================================

    @OneToMany(
            mappedBy = "entrenamiento",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    @JsonManagedReference
    private List<Tiempo> tiempos = new ArrayList<>();


    // ============================================================
    // GET ID
    // ============================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    // ============================================================
    // GET PLACA
    // ============================================================

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }


    // ============================================================
    // GET COLOR
    // ============================================================

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }


    // ============================================================
    // GET OBSERVACIONES
    // ============================================================

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }


    // ============================================================
    // GET RESULTADO
    // ============================================================

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }


    // ============================================================
    // GET FECHA
    // ============================================================

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }


    // ============================================================
    // GET SEXO
    // ============================================================

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }


    // ============================================================
    // GET EDAD
    // ============================================================

    public Integer getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(Integer edadMeses) {
        this.edadMeses = edadMeses;
    }


    // ============================================================
    // CLIENTE
    // ============================================================

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    // ============================================================
    // CAMADA
    // ============================================================

    public Camadas getCamada() {
        return camada;
    }

    public void setCamada(Camadas camada) {
        this.camada = camada;
    }


    // ============================================================
    // TIEMPOS
    // ============================================================

    public List<Tiempo> getTiempos() {
        return tiempos;
    }

    public void setTiempos(List<Tiempo> tiempos) {

        this.tiempos.clear();

        if (tiempos != null) {

            for (Tiempo tiempo : tiempos) {

                if (tiempo != null) {

                    tiempo.setEntrenamiento(this);

                    this.tiempos.add(tiempo);
                }
            }
        }
    }
}