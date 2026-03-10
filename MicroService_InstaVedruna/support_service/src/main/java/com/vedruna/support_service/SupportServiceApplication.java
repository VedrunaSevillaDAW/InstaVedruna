package com.vedruna.support_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del microservicio de Soporte (support_service).
 * 
 * @SpringBootApplication combina tres anotaciones:
 *                        - @Configuration: fuente de definición de beans
 *                        - @EnableAutoConfiguration: configuración automática
 *                        de Spring Boot
 *                        - @ComponentScan: escanea este paquete y subpaquetes
 *                        buscando componentes
 * 
 *                        Este microservicio gestiona los tickets de soporte
 *                        técnico:
 *                        - Crear tickets de incidencias reportadas por usuarios
 *                        - Consultar tickets por usuario o por ID
 *                        - Actualizar el estado de los tickets (ABIERTO →
 *                        EN_PROCESO → CERRADO)
 */
@SpringBootApplication
public class SupportServiceApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(SupportServiceApplication.class, args);
    }

}
