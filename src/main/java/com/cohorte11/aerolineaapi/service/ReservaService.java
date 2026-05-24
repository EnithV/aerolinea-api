package com.cohorte11.aerolineaapi.service;

import com.cohorte11.aerolineaapi.dto.ReservaRequestDTO;
import com.cohorte11.aerolineaapi.dto.ReservaResponseDTO;
import com.cohorte11.aerolineaapi.model.ClaseAsiento;
import com.cohorte11.aerolineaapi.model.Pasajero;
import com.cohorte11.aerolineaapi.model.Reserva;
import com.cohorte11.aerolineaapi.model.Vuelo;
import com.cohorte11.aerolineaapi.repository.PasajeroRepository;
import com.cohorte11.aerolineaapi.repository.ReservaRepository;
import com.cohorte11.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository, PasajeroRepository pasajeroRepository, VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        List<Reserva> reservas = reservaRepository.findAll();
        return reservas.stream()
                .map(ReservaResponseDTO::desde)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null) {
            return null;
        }
        return ReservaResponseDTO.desde(reserva);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) {
            return null;
        }

        Reserva reserva = new Reserva();
        reserva.setFechaReserva(dto.getFechaReserva());
        reserva.setClase(ClaseAsiento.valueOf(dto.getClase()));
        reserva.setPasajero(pasajero);
        reserva.setVuelo(vuelo);

        Reserva saved = reservaRepository.save(reserva);
        return ReservaResponseDTO.desde(saved);
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva reservaExistente = reservaRepository.findById(id).orElse(null);
        if (reservaExistente == null) {
            return null;
        }

        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if (pasajero == null || vuelo == null) {
            return null;
        }

        reservaExistente.setFechaReserva(dto.getFechaReserva());
        reservaExistente.setClase(ClaseAsiento.valueOf(dto.getClase()));
        reservaExistente.setPasajero(pasajero);
        reservaExistente.setVuelo(vuelo);

        Reserva updated = reservaRepository.save(reservaExistente);
        return ReservaResponseDTO.desde(updated);
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }
}