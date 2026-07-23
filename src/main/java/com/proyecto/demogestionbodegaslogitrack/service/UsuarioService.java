package com.proyecto.demogestionbodegaslogitrack.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.proyecto.demogestionbodegaslogitrack.dto.LoginRequest;
import com.proyecto.demogestionbodegaslogitrack.entities.Rol;
import com.proyecto.demogestionbodegaslogitrack.entities.Usuario;
import com.proyecto.demogestionbodegaslogitrack.repository.UsuarioRepository;
import com.proyecto.demogestionbodegaslogitrack.security.JwtService;


@Service
public class UsuarioService {


    private final UsuarioRepository usuarioRepository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;



    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }



    public Usuario registrar(Usuario usuario) {


        usuario.setPassword(
                passwordEncoder.encode(
                        usuario.getPassword()
                )
        );


        if (usuario.getRol() == null) {

            usuario.setRol(Rol.EMPLEADO);

        }


        return usuarioRepository.save(usuario);
    }




    public String login(LoginRequest request) {


        Usuario usuario =
                usuarioRepository
                .findByUsername(request.getUsername())
                .orElseThrow(
                    () -> new RuntimeException(
                            "Usuario no encontrado"
                    )
                );



        if (!passwordEncoder.matches(
                request.getPassword(),
                usuario.getPassword())) {


            throw new RuntimeException(
                    "Contraseña incorrecta"
            );
        }



        return jwtService.generarToken(
                usuario.getUsername()
        );
    }

}