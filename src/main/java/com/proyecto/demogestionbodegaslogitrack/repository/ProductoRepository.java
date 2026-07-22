package com.proyecto.demogestionbodegaslogitrack.repository;

import com.proyecto.demogestionbodegaslogitrack.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}