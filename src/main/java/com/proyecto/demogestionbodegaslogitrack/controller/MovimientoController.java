package com.proyecto.demogestionbodegaslogitrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.demogestionbodegaslogitrack.entities.Movimiento;
import com.proyecto.demogestionbodegaslogitrack.service.MovimientoService;

@RestController
@RequestMapping("/movimientos")
public class MovimientoController {
    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @GetMapping
    public List<Movimiento> listarTodos() {
        return movimientoService.listarTodos();
    }

    @PostMapping
    public Movimiento guardar(@RequestBody Movimiento movimiento) {
        return movimientoService.guardar(movimiento);
    }
}