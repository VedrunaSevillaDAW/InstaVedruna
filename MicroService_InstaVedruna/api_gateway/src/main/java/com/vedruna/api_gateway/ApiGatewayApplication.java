package com.vedruna.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del API Gateway.
 * 
 * @SpringBootApplication - Habilita configuración automática, escaneo de
 *                        componentes
 *                        y configuración de Spring Boot.
 * 
 *                        El API Gateway actúa como punto de entrada único para
 *                        toda la arquitectura de microservicios.
 *                        Sus responsabilidades principales son:
 *                        - Enrutar las peticiones HTTP al microservicio
 *                        correspondiente
 *                        - Actuar como proxy inverso (reverse proxy)
 *                        - Centralizar la gestión de CORS, autenticación y rate
 *                        limiting
 *                        - Simplificar la comunicación del frontend con los
 *                        microservicios
 * 
 *                        La configuración de rutas se define en application.yml
 *                        o application.properties.
 */
@SpringBootApplication
public class ApiGatewayApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot del API Gateway.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }

}
