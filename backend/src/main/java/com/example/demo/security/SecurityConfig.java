package com.example.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

// @Configuration: Indica que una clase es una fuente de configuracion (como un manual de instrucciones).
//                 Le dice a Spring que dentro de esta clase habrá métodos que definirán y registrarán objetos que la aplicación
//                 necesita para funcionar.
// @Bean: Metodo gestionado por Spring. Le dice: "Ejecuta este metodo, toma el objeto que devuelve (el retorno) y guardalo bajo tu control
//                          para que cualquiera pueda usarlo (inyección de dependencias) sin necesidad de hacerle un new".

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
    // Encripta la contrasena del usuario.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Configura la cadena de filtros de seguridad de Spring Security. Define que endpoints son
    // son publicos y cuales requieren de un user autenticado. HttpSecurity http es como un lienzo en donde se escriben las reglas.
    // throws Exception: Delega a Spring el manejo de cualquier fallo interno que ocurra al construir las reglas.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable) // Desactiva la protección contra ataques de falsificación (ya que es una api REST y no usa cookies)
                .authorizeHttpRequests(authRequest -> // Abre el bloque de configuracion para decidir quien tiene permiso de acceder a cada endpoint.
                        authRequest
                                .requestMatchers("/api/auth/login", "/api/usuarios/registro", "/api/minutas/**").permitAll() // Se especifican los endpoints públicos y .permitAll() hace que cualquier usuario pueda enviar peticiones.
                                .anyRequest().authenticated() // Pide que cualquier otra petición no definida en requestMatcher debe estar obligatoriamente autenticada.
                )
                .build();  // Se construye el objeto securityFilterChain con todas las reglas declaradas.
    }
}
