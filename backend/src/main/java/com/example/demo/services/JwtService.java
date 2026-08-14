package com.example.demo.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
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
        // Asegura que la clave cumpla con la longitud y los estandares mínimos de seguridad para el algoritmo de firma.
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Extrae el correo (subject) almacenado dentro del token.
    // Es el mismo correo que se guardo al momento de generar el token en el login.
    public String getCorreoFromToken(String token) {
        final Claims claims = obtenerClaims(token);
        return claims.getSubject();
    }

    // Extrae la fecha de expiracion del token.
    public Date getExpirationFromToken(String token) {
        final Claims claims = obtenerClaims(token);
        return claims.getExpiration();
    }

    // Indica si el token ya vencio, comparando su fecha de expiración contra el momento actual.
    public boolean isTokenExpired(String token) {
        return getExpirationFromToken(token).before(new Date());
    }

    // Valida que el token sea legitimo para un usuario especifico:
    //    - El correo dentro del token debe coincidir con el correo del usuario cargado desde la BD
    //    - El token no debe estar expirado
    // Se usa en el filtro (JwtAuthenticationFilter) antes de autenticar la petición.
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String correo = getCorreoFromToken(token);
        return (correo.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    // Desencripta y verifica la firma del token, devolviendo su contenido (Claims).
    // Si el token fue alterado o la firma no coincide con la SECRET_KEY, esto lanza una excepción.
    private Claims obtenerClaims(String token) {
        return Jwts
                .parser() // Inicia el lector de JWT
                .setSigningKey(obtenerFirma()) // Se le pasa la SECRET_KEY para ver que la firma sea autentica.
                .build() // Construye el parser
                .parseClaimsJws(token) // Lee el token
                .getBody(); // Extrae el cuerpo del mensaje donde viajan los datos.
    }

//    // Convierte la SECRET_KEY (en Base64) a un objeto Key utilizable.
//    private Key getKey() {
//        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY); // Decodifica el texto de la variable SECRET_KEY desde su formato BASE64 a un arreglo de bytes puros
//        return Keys.hmacShaKeyFor(keyBytes); // Transforma esos bytes en una llave criptográfica valida para el algoritmo de Spring Security
//    }
}
