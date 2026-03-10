package com.vedruna.auth_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Clase principal del microservicio de Autenticación (auth_service).
 * 
 * @SpringBootApplication - Habilita la configuración automática de Spring Boot,
 *                        el escaneo de componentes y la configuración.
 * 
 * @EnableFeignClients - Habilita los clientes Feign para realizar llamadas HTTP
 *                     declarativas a otros microservicios (en este caso, al
 *                     user_service).
 *                     Feign permite definir interfaces Java que actúan como
 *                     clientes REST.
 * 
 *                     Este microservicio se encarga de:
 *                     - Autenticación de usuarios (login)
 *                     - Generación y validación de tokens JWT
 *                     - Comunicación con el user_service para verificar
 *                     credenciales
 */
@SpringBootApplication
@EnableFeignClients
public class AuthServiceApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);
    }

}
