package com.vedruna.auth_service.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Configuración de seguridad de Spring Security para el auth_service.
 * 
 * @Configuration - Marca esta clase como fuente de configuración de beans.
 * @EnableWebSecurity - Habilita la configuración de seguridad web de Spring
 *                    Security.
 * 
 *                    Define:
 *                    - Qué endpoints son públicos y cuáles requieren
 *                    autenticación
 *                    - La política de sesiones (sin estado / stateless para
 *                    APIs REST)
 *                    - El codificador de contraseñas (BCrypt)
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Configura la cadena de filtros de seguridad HTTP.
     * 
     * @Bean - Registra el SecurityFilterChain como un bean de Spring.
     * 
     *       Configuración:
     *       - CSRF deshabilitado: no es necesario en APIs REST que usan tokens JWT
     *       - Endpoints públicos (sin autenticación):
     *       - /api/auth/** → endpoints de login/registro
     *       - /v3/api-docs/** → documentación de la API (OpenAPI/Swagger)
     *       - /swagger-ui/** → interfaz visual de Swagger
     *       - Todos los demás endpoints requieren autenticación
     *       - Política de sesiones STATELESS: no se crean sesiones HTTP
     *       (cada petición debe incluir su propio token JWT)
     * 
     * @param http configurador de seguridad HTTP
     * @return cadena de filtros de seguridad configurada
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // Deshabilitar CSRF (no necesario con JWT)
                .authorizeHttpRequests(auth -> auth
                        // Permitir acceso sin autenticación a estos endpoints
                        .requestMatchers("/api/auth/**", "/v3/api-docs/**", "/swagger-ui/**").permitAll()
                        // Cualquier otra petición requiere autenticación
                        .anyRequest().authenticated())
                // Sin sesiones HTTP (arquitectura stateless con JWT)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .build();
    }

    /**
     * Bean para codificar y verificar contraseñas usando el algoritmo BCrypt.
     * BCrypt genera un hash diferente cada vez para la misma contraseña (incluye un
     * salt aleatorio),
     * lo que lo hace resistente a ataques de diccionario y rainbow tables.
     * 
     * @return instancia de BCryptPasswordEncoder
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
