package com.proyecto.demogestionbodegaslogitrack.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.demogestionbodegaslogitrack.entities.Usuario;
import com.proyecto.demogestionbodegaslogitrack.service.UsuarioService;
import com.proyecto.demogestionbodegaslogitrack.dto.LoginRequest;
import com.proyecto.demogestionbodegaslogitrack.dto.LoginResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioService usuarioService;

    public AuthController(
            UsuarioService usuarioService) {

        this.usuarioService = usuarioService;
    }

    @PostMapping("/register")
    public ResponseEntity<Usuario> registrar(
            @RequestBody Usuario usuario) {

        return ResponseEntity.ok(
                usuarioService.registrar(usuario));
    }

@PostMapping("/login")
public ResponseEntity<LoginResponse> login(
        @RequestBody LoginRequest request) {

    System.out.println("ENTRO A LOGIN");

    String token =
            usuarioService.login(request);

    return ResponseEntity.ok(
            new LoginResponse(token)
    );
}
}