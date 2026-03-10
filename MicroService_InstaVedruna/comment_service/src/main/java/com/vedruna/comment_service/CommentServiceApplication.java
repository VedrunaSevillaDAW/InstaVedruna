package com.vedruna.comment_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal del microservicio de Comentarios (comment_service).
 * 
 * @SpringBootApplication combina tres anotaciones:
 *                        - @Configuration: fuente de configuración de beans
 *                        - @EnableAutoConfiguration: configuración automática
 *                        de Spring Boot
 *                        - @ComponentScan: escanea este paquete y subpaquetes
 *                        buscando componentes
 * 
 *                        Este microservicio permite:
 *                        - Crear comentarios en publicaciones
 *                        - Responder a comentarios existentes (comentarios
 *                        anidados/hilos)
 *                        - Obtener comentarios de una publicación con sus
 *                        respuestas
 *                        - Eliminar comentarios
 */
@SpringBootApplication
public class CommentServiceApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot.
     * 
     * @param args argumentos de línea de comandos (opcionales)
     */
    public static void main(String[] args) {
        SpringApplication.run(CommentServiceApplication.class, args);
    }

}
