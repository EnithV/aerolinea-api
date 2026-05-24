package com.cohorte11.aerolineaapi.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ReservaRequestDTO {

    @NotNull(message = "La fecha de reserva es obligatoria")
    private LocalDateTime fechaReserva;

    @NotNull(message = "La clase del asiento es obligatoria")
    private String clase;

    @NotNull(message = "El id del pasajero es obligatorio")
    private Long pasajeroId;

    @NotNull(message = "El id del vuelo es obligatorio")
    private Long vueloId;

    public ReservaRequestDTO() {
    }

    public ReservaRequestDTO(LocalDateTime fechaReserva, String clase, Long pasajeroId, Long vueloId) {
        this.fechaReserva = fechaReserva;
        this.clase = clase;
        this.pasajeroId = pasajeroId;
        this.vueloId = vueloId;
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

    public Long getVueloId() {
        return vueloId;
    }

    public void setVueloId(Long vueloId) {
        this.vueloId = vueloId;
    }
}