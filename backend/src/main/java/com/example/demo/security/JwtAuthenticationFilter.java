package com.example.demo.security;

import com.example.demo.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

// @Component: Le indica a Spring Boot que esta clase es un componente oficial del sistema y debe mantenerlo activo en memoria.

@Component
@RequiredArgsConstructor

public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService; // Interfaz nativa de Spring security diseñada para ir a la BD y traer la info del usuario a partir de su nombre o correo.

    @Override
    // Revisa la petición HTTP para verificar si el usuario está autenticado o no antes de que llegue al controlador.
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        final String token = getTokenFromRequest(request); // Se obtiene el token
        final String correoUsuario;

        // Si no hay token, el filtro no hace nada y deja pasar la petición (para que se pueda llegar al login o al registro de usuario).
        if (token == null) {
            filterChain.doFilter(request, response);
            return;
        }

        // Se obtiene el usuario (subject) desencriptando el token.
        correoUsuario = jwtService.getCorreoFromToken(token);

        // Si el token trae un correo y el usuario aún no está autenticado en el momento de la petición:
        if (correoUsuario != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Se busca al usuario en la base de datos.
            UserDetails userDetails = userDetailsService.loadUserByUsername(correoUsuario);

            // Se verifica que el token sea valido y no haya expirado.
            if (userDetails.isEnabled() && jwtService.isTokenValid(token, userDetails)){
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken( // Objeto que Spring Security usa internamente para representar "esta petición está autenticada como este usuario".
                        userDetails, // Usuario
                        null, // Contraseña (no hace falta porque ya se valido el token)
                        userDetails.getAuthorities()); // Roles/permisos

                // Se agregan detalles técnicos de la petición (como la IP de origen)
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Se guarda la autenticación en el contexto. Este es el paso que autentica realmente al usuario para el resto del procesamiento de la petición.
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Se deja continuar a la petición (pasa al siguiente filtro o directamente al controlador). Si no existiera, la petición queda atrapada en este filtro por siempre.
        filterChain.doFilter(request, response);
    }

    private String getTokenFromRequest(HttpServletRequest request) {
        final String authHeader = request.getHeader("Authorization"); // Se extrae el Header de la petición (el que se llame Authorization)

        // Se valida que el texto exista y que comience con el estándar para enviar JWTs "Bearer "
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            return authHeader.substring(7); // Se cortan los primeros 7 caracteres ("Bearer ") y se devuelve el token puro
        }

        // Si no viene el header o viene mal formado, devolvemos null
        return null;
    }

    // Sin este filtro, Spring Security nunca se enteraría de quien esta haciendo la petición, aunque el token sea valido.
    // SecurityContextHolder.getContext().setAuthentication(authToken): Le dice a Spring Security que la petición viene de tal usuario.
    // Si eso no ocurriera, toda peticion llegaria no autenticada, esto implica:
    // 1. Que el sistema bloqueará automáticamente el acceso a cualquier ruta privada, devolviendo un error 403 (Forbidden) o 401 (Unauthorized) por defecto.
    // 2. Que dentro de tus Controladores sería imposible usar herramientas para extraer al usuario actual. Por ejemplo, si un deportista pide "mi-dieta", el controlador no tendría cómo saber a qué deportista buscar en la base de datos.
    // 3. Que la seguridad basada en roles dejaría de funcionar (nadie sería reconocido como "ADMIN" o "DEPORTISTA").
    // En resumen: sin esta línea, el token en Postman sería solo un texto inútil y el servidor trataría a todos los usuarios como extraños anónimos.
}
