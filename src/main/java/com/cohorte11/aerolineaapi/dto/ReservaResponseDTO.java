package com.cohorte11.aerolineaapi.dto;

import com.cohorte11.aerolineaapi.model.Reserva;
import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;
    private LocalDateTime fechaReserva;
    private String clase;
    private Long pasajeroId;
    private String pasajeroNombre;
    private Long vueloId;
    private String vueloOrigen;
    private String vueloDestino;
    private String vueloEstado;

    public ReservaResponseDTO() {
    }

    public ReservaResponseDTO(Long id, LocalDateTime fechaReserva, String clase, Long pasajeroId, String pasajeroNombre, Long vueloId, String vueloOrigen, String vueloDestino, String vueloEstado) {
        this.id = id;
        this.fechaReserva = fechaReserva;
        this.clase = clase;
        this.pasajeroId = pasajeroId;
        this.pasajeroNombre = pasajeroNombre;
        this.vueloId = vueloId;
        this.vueloOrigen = vueloOrigen;
        this.vueloDestino = vueloDestino;
        this.vueloEstado = vueloEstado;
    }

    public static ReservaResponseDTO desde(Reserva reserva) {
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getFechaReserva(),
                reserva.getClase().name(),
                reserva.getPasajero().getId(),
                reserva.getPasajero().getNombre() + " " + reserva.getPasajero().getApellido(),
                reserva.getVuelo().getId(),
                reserva.getVuelo().getOrigen(),
                reserva.getVuelo().getDestino(),
                reserva.getVuelo().getEstado().name()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }

    public void setFechaReserva(LocalDateTime fechaReserva) {
        this.fechaReserva = fechaReserva;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public Long getPasajeroId() {
        return pasajeroId;
    }

    public void setPasajeroId(Long pasajeroId) {
        this.pasajeroId = pasajeroId;
    }

    public String getPasajeroNombre() {
        return pasajeroNombre;
    }

    public void setPasajeroNombre(String pasajeroNombre) {
        this.pasajeroNombre = pasajeroNombre;
    }

    public Long getVueloId() {
        return vueloId;
    }

    public void setVueloId(Long vueloId) {
        this.vueloId = vueloId;
    }

    public String getVueloOrigen() {
        return vueloOrigen;
    }

    public void setVueloOrigen(String vueloOrigen) {
        this.vueloOrigen = vueloOrigen;
    }

    public String getVueloDestino() {
        return vueloDestino;
    }

    public void setVueloDestino(String vueloDestino) {
        this.vueloDestino = vueloDestino;
    }

    public String getVueloEstado() {
        return vueloEstado;
    }

    public void setVueloEstado(String vueloEstado) {
        this.vueloEstado = vueloEstado;
    }
}