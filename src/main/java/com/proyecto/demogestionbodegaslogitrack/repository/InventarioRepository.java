package com.proyecto.demogestionbodegaslogitrack.repository;

import com.proyecto.demogestionbodegaslogitrack.entities.Inventario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {

}