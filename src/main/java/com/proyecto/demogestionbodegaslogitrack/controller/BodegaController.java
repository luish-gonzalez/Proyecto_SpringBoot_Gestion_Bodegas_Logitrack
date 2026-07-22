package com.proyecto.demogestionbodegaslogitrack.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import com.proyecto.demogestionbodegaslogitrack.entities.Bodega;
import com.proyecto.demogestionbodegaslogitrack.service.BodegaService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/bodegas")
public class BodegaController {

    private final BodegaService bodegaService;

    public BodegaController(BodegaService bodegaService) {
        this.bodegaService = bodegaService;
    }

    @GetMapping
    public List<Bodega> listarTodas() {
        return bodegaService.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Bodega> buscarPorId(@PathVariable Long id) {
        return bodegaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Bodega guardar(@Valid @RequestBody Bodega bodega) {
        return bodegaService.guardar(bodega);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Bodega> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Bodega datosNuevos) {

        return bodegaService.actualizar(id, datosNuevos)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (bodegaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}



