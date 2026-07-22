package com.proyecto.demogestionbodegaslogitrack.service;

import com.proyecto.demogestionbodegaslogitrack.entities.Bodega;
import com.proyecto.demogestionbodegaslogitrack.repository.BodegaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BodegaService {
    
    private final BodegaRepository bodegaRepository;

    public BodegaService(BodegaRepository bodegaRepository) {
        this.bodegaRepository = bodegaRepository;
    }

    public List<Bodega> listarTodas() {
        return bodegaRepository.findAll();
    }

    public Bodega guardar(Bodega bodega) {
        return bodegaRepository.save(bodega);
    }

    public Optional<Bodega> buscarPorId(Long id) {
        return bodegaRepository.findById(id);
    }

    public Optional<Bodega> actualizar(Long id, Bodega datosNuevos) {
        return bodegaRepository.findById(id).map(bodegaExistente -> {
            bodegaExistente.setNombre(datosNuevos.getNombre());
            bodegaExistente.setUbicacion(datosNuevos.getUbicacion());
            bodegaExistente.setCapacidad(datosNuevos.getCapacidad());
            bodegaExistente.setEncargado(datosNuevos.getEncargado());

            return bodegaRepository.save(bodegaExistente);
        });
    }

    public boolean eliminar(Long id) {
        if (!bodegaRepository.existsById(id)) {
            return false;
        }

        bodegaRepository.deleteById(id);
        return true;
    }
}
