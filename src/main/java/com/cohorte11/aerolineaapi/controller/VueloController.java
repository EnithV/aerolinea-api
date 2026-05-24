package com.cohorte11.aerolineaapi.controller;

import com.cohorte11.aerolineaapi.model.Vuelo;
import com.cohorte11.aerolineaapi.service.VueloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Vuelos", description = "Gestión de vuelos de la aerolínea")
@RestController
@RequestMapping("/vuelos")
public class VueloController {

    private final VueloService vueloService;

    @Autowired
    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @Operation(summary = "Listar todos los vuelos")
    @GetMapping
    public ResponseEntity<List<Vuelo>> getAllVuelos() {
        return ResponseEntity.ok(vueloService.findAll());
    }

    @Operation(summary = "Buscar vuelo por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> getVueloById(@PathVariable Long id) {
        Vuelo vuelo = vueloService.findById(id);
        if (vuelo == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vuelo);
    }

    @Operation(summary = "Crear un nuevo vuelo")
    @PostMapping
    public ResponseEntity<Vuelo> createVuelo(@Valid @RequestBody Vuelo vuelo) {
        Vuelo nuevoVuelo = vueloService.save(vuelo);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoVuelo);
    }

    @Operation(summary = "Actualizar un vuelo existente")
    @PutMapping("/{id}")
    public ResponseEntity<Vuelo> updateVuelo(@PathVariable Long id, @Valid @RequestBody Vuelo datos) {
        Vuelo vueloActualizado = vueloService.update(id, datos);
        if (vueloActualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vueloActualizado);
    }

    @Operation(summary = "Eliminar un vuelo por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVuelo(@PathVariable Long id) {
        vueloService.delete(id);
        return ResponseEntity.noContent().build();
    }
}