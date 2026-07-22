package com.proyecto.demogestionbodegaslogitrack.repository;

import com.proyecto.demogestionbodegaslogitrack.entities.Movimiento;

import org.springframework.data.jpa.repository.JpaRepository;


public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

}