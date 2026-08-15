package com.example.demo.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
import java.util.Arrays;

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

    // SOLO DEBE HABER UN MÉTODO COMO ESTE
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Agregamos el CORS
            .cors(cors -> cors.configurationSource(corsConfigurationSource())) 
            // 2. Desactivamos CSRF (necesario para JWT)
            .csrf(csrf -> csrf.disable()) 
            // 3. Configuramos las rutas
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll() // Deja pasar el Preflight de Vue
                .requestMatchers("/api/auth/**").permitAll() // Rutas de login públicas
                .anyRequest().authenticated() // El resto protegidas
            )
            // 4. Mantenemos tu configuración Stateless para el JWT
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            // 5. Mantenemos tu filtro de JWT
            .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class); 

        return http.build();
    }

    // Este es el Bean de CORS que te pasé antes, este SÍ debe ir separado
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173")); // El puerto de tu Vue
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
