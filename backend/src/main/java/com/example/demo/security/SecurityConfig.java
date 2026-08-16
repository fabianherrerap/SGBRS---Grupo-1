package com.example.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

// @Configuration: Indica que una clase es una fuente de configuracion (como un manual de instrucciones).
//                 Le dice a Spring que dentro de esta clase habrá métodos que definirán y registrarán objetos que la aplicación
//                 necesita para funcionar.
// @Bean: Metodo gestionado por Spring. Le dice: "Ejecuta este metodo, toma el objeto que devuelve (el retorno) y guardalo bajo tu control
//                          para que cualquiera pueda usarlo (inyección de dependencias) sin necesidad de hacerle un new".

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;

    // Encripta la contrasena del usuario.
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Conecta el UserDetailsService (busca usuarios en la BD) con el PasswordEncoder, para que Spring Security sepa como autenticar credenciales.
//    @Bean
//    public DaoAuthenticationProvider authenticationProvider() {
//        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
//        provider.setPasswordEncoder(passwordEncoder());
//        return provider;
//    }

    // Expone el AuthenticationManager de Spring, por si se necesita autenticar manualmente
    // (por ejemplo, si más adelante el login se hace vía AuthenticationManager en vez de manual).
//    @Bean
//    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//        return config.getAuthenticationManager();
//    }

    // Configura la cadena de filtros de seguridad de Spring Security. Define que endpoints son
    // son publicos y cuales requieren de un user autenticado. HttpSecurity http es como un lienzo en donde se escriben las reglas.
    // throws Exception: Delega a Spring el manejo de cualquier fallo interno que ocurra al construir las reglas.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

            return http
                    .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                    .csrf(AbstractHttpConfigurer::disable) // Desactiva la protección contra ataques de falsificación (ya que es una api REST y no usa cookies)
                    .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                    .authorizeHttpRequests(authRequest -> // Abre el bloque de configuracion para decidir quien tiene permiso de acceder a cada endpoint.
                        authRequest
                                .requestMatchers("/api/auth/**", "/api/minutas/**").permitAll() // Se especifican los endpoints públicos y .permitAll() hace que cualquier usuario pueda enviar peticiones.
                                .requestMatchers("/api/admin/**").hasRole("ADMIN") // Solo usuarios con rol ADMIN
                                .anyRequest().authenticated() // Pide que cualquier otra petición no definida en requestMatchers debe estar obligatoriamente autenticada.
                )

                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .build();  // Se construye el objeto securityFilterChain con todas las reglas declaradas.
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(List.of("http://localhost:5173","http://localhost:8080"));
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("*"));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

}
