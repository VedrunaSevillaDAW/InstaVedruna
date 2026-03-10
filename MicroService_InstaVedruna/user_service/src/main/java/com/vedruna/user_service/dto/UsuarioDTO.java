package com.vedruna.user_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) que representa la información de un usuario.
 * 
 * Los DTOs se usan para transferir datos entre el cliente y el servidor,
 * exponiendo solo los campos necesarios (sin exponer la entidad JPA
 * directamente).
 * Esto mejora la seguridad y el desacoplamiento.
 * 
 * @Data - Lombok genera getters, setters, toString(), equals() y hashCode()
 * @NoArgsConstructor - Constructor sin argumentos
 * @AllArgsConstructor - Constructor con todos los argumentos
 * @Schema - Anotación de Swagger/OpenAPI para documentar este DTO en la API
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO que representa la información de un usuario")
public class UsuarioDTO {

    /**
     * ID de Google del usuario (identificador único proporcionado por Google OAuth)
     */
    @Schema(description = "ID de Google del usuario", example = "1234567890abcdef")
    private String userId;

    /** Correo electrónico del usuario */
    @Schema(description = "Correo electrónico del usuario", example = "usuario@ejemplo.com")
    private String email;

    /** Nombre del usuario (campo given_name de Google) */
    @Schema(description = "Nombre del usuario (given_name de Google)", example = "Ana")
    private String givenName;

    /** URL de la foto de perfil del usuario */
    @Schema(description = "URL de la foto de perfil del usuario", example = "https://example.com/profile.jpg")
    private String profileImageUrl;

}
