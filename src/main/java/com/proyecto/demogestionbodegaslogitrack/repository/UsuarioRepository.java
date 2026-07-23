package com.proyecto.demogestionbodegaslogitrack.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.demogestionbodegaslogitrack.entities.Usuario;


public interface UsuarioRepository 
        extends JpaRepository<Usuario, Long> {


    Optional<Usuario> findByUsername(String username);

}