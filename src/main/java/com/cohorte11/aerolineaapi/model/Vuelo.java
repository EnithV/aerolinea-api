package com.cohorte11.aerolineaapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "vuelos")
public class Vuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El destino no puede estar vacío")
    @Column(nullable = false)
    private String destino;

    @NotNull(message = "El estado del vuelo es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoVuelo estado;

    @NotBlank(message = "El origen no puede estar vacío")
    @Column(nullable = false)
    private String origen;

    @NotNull(message = "La fecha y hora del vuelo son obligatorias")
    @Column(nullable = false)
    private LocalDateTime fechaHora;

    public Vuelo() {}

    public Vuelo(String destino, EstadoVuelo estado, String origen, LocalDateTime fechaHora) {
        this.destino = destino;
        this.estado = estado;
        this.origen = origen;
        this.fechaHora = fechaHora;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public EstadoVuelo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVuelo estado) {
        this.estado = estado;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }
}