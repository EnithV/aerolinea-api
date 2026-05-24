package com.cohorte11.aerolineaapi.service;

import com.cohorte11.aerolineaapi.model.Vuelo;
import com.cohorte11.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VueloService {
    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo findById(Long id) {
        return vueloRepository.findById(id).orElse(null);
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo update(Long id, Vuelo datos) {
        Vuelo vueloExistente = vueloRepository.findById(id).orElse(null);
        if (vueloExistente == null) {
            return null;
        }
        vueloExistente.setOrigen(datos.getOrigen());
        vueloExistente.setDestino(datos.getDestino());
        vueloExistente.setFechaHora(datos.getFechaHora());
        vueloExistente.setEstado(datos.getEstado());
        return vueloRepository.save(vueloExistente);
    }

    public void delete(Long id) {
        vueloRepository.deleteById(id);
    }
}