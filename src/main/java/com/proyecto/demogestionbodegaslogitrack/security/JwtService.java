package com.proyecto.demogestionbodegaslogitrack.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;

@Service
public class JwtService {

    private final String SECRET = "logitrackclavejwtsegura123456789012345";

    public String generarToken(String username) {

        SecretKey key = Keys.hmacShaKeyFor(
                SECRET.getBytes());

        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + 3600000))
                .signWith(key)
                .compact();

    }

    public String obtenerUsername(String token) {

        SecretKey key = Keys.hmacShaKeyFor(
                SECRET.getBytes());

        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }

}