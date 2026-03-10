package com.vedruna.user_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del microservicio de Usuarios.
 * 
 * @SpringBootApplication combina tres anotaciones:
 *                        - @Configuration: marca esta clase como fuente de
 *                        configuración de beans
 *                        - @EnableAutoConfiguration: habilita la configuración
 *                        automática de Spring Boot
 *                        - @ComponentScan: escanea este paquete y subpaquetes
 *                        buscando componentes (@Controller, @Service, etc.)
 * 
 *                        Este microservicio se encarga de gestionar todo lo
 *                        relacionado con los usuarios:
 *                        - CRUD de usuarios (crear, leer, actualizar)
 *                        - Sistema de seguimiento entre usuarios (seguir, dejar
 *                        de seguir, aceptar solicitudes)
 *                        - Búsqueda y sugerencias de usuarios
 */
@SpringBootApplication
public class UserServiceApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot.
     * SpringApplication.run() inicializa el contexto de Spring,
     * levanta el servidor embebido Tomcat y despliega la aplicación.
     * 
     * @param args argumentos de línea de comandos (opcionales)
     */
    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

}