package com.proyecto.demogestionbodegaslogitrack.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.proyecto.demogestionbodegaslogitrack.entities.Auditoria;
import com.proyecto.demogestionbodegaslogitrack.repository.AuditoriaRepository;

@Service
public class AuditoriaService {
    private final AuditoriaRepository auditoriaRepository;

    public AuditoriaService(
            AuditoriaRepository auditoriaRepository) {

        this.auditoriaRepository = auditoriaRepository;
    }

    public List<Auditoria> listarTodas() {
        return auditoriaRepository.findAll();
    }

}