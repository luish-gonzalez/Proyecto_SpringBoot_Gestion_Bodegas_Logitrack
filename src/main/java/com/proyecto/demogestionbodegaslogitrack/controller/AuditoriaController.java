package com.proyecto.demogestionbodegaslogitrack.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.demogestionbodegaslogitrack.entities.Auditoria;
import com.proyecto.demogestionbodegaslogitrack.service.AuditoriaService;

@RestController
@RequestMapping("/auditorias")
public class AuditoriaController {

    private final AuditoriaService auditoriaService;

    public AuditoriaController(
            AuditoriaService auditoriaService) {

        this.auditoriaService = auditoriaService;
    }

    @GetMapping
    public List<Auditoria> listarTodas() {
        return auditoriaService.listarTodas();
    }
}
