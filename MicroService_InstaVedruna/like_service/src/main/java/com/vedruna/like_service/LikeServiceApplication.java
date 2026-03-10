package com.vedruna.like_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Clase principal del microservicio de Likes (like_service).
 * 
 * @SpringBootApplication - Habilita configuración automática, escaneo de
 *                        componentes
 *                        y configuración de Spring Boot.
 * 
 * @EnableFeignClients - Habilita los clientes Feign para realizar llamadas HTTP
 *                     declarativas a otros microservicios.
 * 
 *                     Este microservicio se encarga de gestionar los "me gusta"
 *                     (likes) que los usuarios
 *                     dan a las publicaciones. Permite crear, eliminar y
 *                     consultar likes.
 */
@SpringBootApplication
@EnableFeignClients
public class LikeServiceApplication {

    /**
     * Método principal que arranca la aplicación Spring Boot.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        SpringApplication.run(LikeServiceApplication.class, args);
    }
}
