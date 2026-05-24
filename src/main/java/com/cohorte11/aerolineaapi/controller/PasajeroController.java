package com.cohorte11.aerolineaapi.controller;

import com.cohorte11.aerolineaapi.model.Pasajero;
import com.cohorte11.aerolineaapi.service.PasajeroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Pasajeros", description = "Gestión de pasajeros de la aerolínea")
@RestController
@RequestMapping("/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    @Autowired
    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @Operation(summary = "Listar todos los pasajeros")
    @GetMapping
    public ResponseEntity<List<Pasajero>> getAllPasajeros() {
        return ResponseEntity.ok(pasajeroService.findAll());
    }

    @Operation(summary = "Buscar pasajero por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Pasajero> getPasajeroById(@PathVariable Long id) {
        Pasajero pasajero = pasajeroService.findById(id);
        if (pasajero == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pasajero);
    }

    @Operation(summary = "Crear un nuevo pasajero")
    @PostMapping
    public ResponseEntity<Pasajero> createPasajero(@Valid @RequestBody Pasajero pasajero) {
        Pasajero nuevoPasajero = pasajeroService.save(pasajero);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPasajero);
    }

    @Operation(summary = "Actualizar un pasajero existente")
    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> updatePasajero(@PathVariable Long id, @Valid @RequestBody Pasajero datos) {
        Pasajero pasajeroActualizado = pasajeroService.update(id, datos);
        if (pasajeroActualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pasajeroActualizado);
    }

    @Operation(summary = "Eliminar un pasajero por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePasajero(@PathVariable Long id) {
        pasajeroService.delete(id);
        return ResponseEntity.noContent().build();
    }
}