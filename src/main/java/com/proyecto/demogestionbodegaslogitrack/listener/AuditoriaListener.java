package com.proyecto.demogestionbodegaslogitrack.listener;

import com.proyecto.demogestionbodegaslogitrack.entities.Auditoria;
import com.proyecto.demogestionbodegaslogitrack.repository.AuditoriaRepository;

import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
public class AuditoriaListener {

    private final AuditoriaRepository auditoriaRepository;

    // Se agrega @Lazy para evitar el ciclo en el arranque
    public AuditoriaListener(@Lazy AuditoriaRepository auditoriaRepository) {
        this.auditoriaRepository = auditoriaRepository;
    }

    @PostPersist
    public void despuesInsertar(Object entidad) {
        // Evitamos auditar la propia entidad Auditoria
        if (entidad instanceof Auditoria) return;

        Auditoria auditoria = new Auditoria();
        auditoria.setTipoOperacion("INSERT");
        auditoria.setEntidadAfectada(entidad.getClass().getSimpleName());
        auditoria.setValoresNuevos(entidad.toString());

        auditoriaRepository.save(auditoria);
    }

    @PostUpdate
    public void despuesActualizar(Object entidad) {
        if (entidad instanceof Auditoria) return;

        Auditoria auditoria = new Auditoria();
        auditoria.setTipoOperacion("UPDATE");
        auditoria.setEntidadAfectada(entidad.getClass().getSimpleName());
        auditoria.setValoresNuevos(entidad.toString());

        auditoriaRepository.save(auditoria);
    }

    @PostRemove
    public void despuesEliminar(Object entidad) {
        if (entidad instanceof Auditoria) return;

        Auditoria auditoria = new Auditoria();
        auditoria.setTipoOperacion("DELETE");
        auditoria.setEntidadAfectada(entidad.getClass().getSimpleName());
        auditoria.setValoresAnteriores(entidad.toString());

        auditoriaRepository.save(auditoria);
    }
}