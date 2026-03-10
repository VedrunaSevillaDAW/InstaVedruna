package com.vedruna.auth_service.client;

import com.vedruna.auth_service.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Cliente Feign para comunicarse con el microservicio de usuarios
 * (user_service).
 * 
 * @FeignClient - Define un cliente HTTP declarativo. Spring Cloud genera
 *              automáticamente
 *              la implementación en tiempo de ejecución.
 *              - name = "user-service": nombre lógico del servicio (usado para
 *              descubrimiento de servicios)
 *              - url = "http://localhost:8085": URL base del user_service (para
 *              desarrollo local)
 * 
 *              En producción, se podría usar un servicio de descubrimiento
 *              (Eureka, Consul)
 *              en lugar de la URL fija.
 */
@FeignClient(name = "user-service", url = "http://localhost:8085")
public interface UserClient {

    /**
     * Obtiene un usuario por su nombre de usuario (username) desde el user_service.
     * Hace una petición GET a http://localhost:8085/api/users/username/{username}
     * 
     * @param username nombre de usuario a buscar
     * @return UserDTO con los datos del usuario (incluido el hash de la contraseña)
     */
    @GetMapping("/api/users/username/{username}")
    UserDTO getUserByUsername(@PathVariable("username") String username);
}
