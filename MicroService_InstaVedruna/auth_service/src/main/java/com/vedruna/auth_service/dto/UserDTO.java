package com.vedruna.auth_service.dto;

import lombok.Data;

/**
 * DTO que representa los datos del usuario obtenidos del user_service.
 * Se usa internamente en el auth_service para validar las credenciales del
 * usuario.
 * 
 * @Data - Lombok genera getters, setters, toString(), etc.
 */
@Data
public class UserDTO {
    /** ID único del usuario en la base de datos */
    private Long id;
    /** Nombre de usuario para identificarse en el sistema */
    private String username;
    /** Correo electrónico del usuario */
    private String email;
    /**
     * Hash de la contraseña (BCrypt). Necesario para validar las credenciales
     * durante el login
     */
    private String password;
    /** Rol del usuario (ej: "ADMIN", "USER"). Se incluye en el token JWT */
    private String role;
}
