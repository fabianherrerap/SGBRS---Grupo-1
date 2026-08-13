package com.example.demo.services;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;

@Service
public class JwtService {
    private static final String SECRET_KEY = "EstaEsUnaClaveSuperSecretaYExtraLargaParaElProyectoGrupo1";

    // Metodo para crear y firmar un token JWT cuando un usuario inicia sesion. Recibe el correo que servirá como identificador.
    public String generarToken(String correo) {
        return Jwts.builder()
                .setSubject(correo) // Se guarda el correo dentro del token. Es a quien el pertenece el token
                .setIssuedAt(new Date(System.currentTimeMillis())) // Se indica la fecha de creacion del token
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // Define la fecha de expiración (24 horas)
                .signWith(obtenerFirma(), SignatureAlgorithm.HS256) // Se firma digitalmente con la clave secreta usando el algoritmo HS256
                .compact(); // Se convierte a un String
    }

    // Transforma la clave secreta de texto plano (String) en una clave encriptada.
    // Es utilizada por Spring Security para firmar y verificar la autenticidad de los tokens JWT.
    private Key obtenerFirma() {
        // Convierte el String "SECRET_KEY" en un arreglo de bytes utilizando la codificacion por defecto.
        byte[] keyBytes = SECRET_KEY.getBytes();

        // Genera una clave encriptada HMAC-SHA a partir de los bytes.
        // Asegura que la clave cumpla con la longitud y los estándares mínimos de seguridad para el algoritmo de firma.
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
