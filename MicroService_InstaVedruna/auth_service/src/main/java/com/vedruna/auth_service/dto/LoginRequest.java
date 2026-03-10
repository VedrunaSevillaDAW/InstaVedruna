package com.vedruna.auth_service.dto;

import lombok.Data;

/**
 * DTO de petición de login.
 * Contiene las credenciales que el usuario envía para iniciar sesión.
 * 
 * @Data - Lombok genera getters, setters, toString(), etc.
 */
@Data
public class LoginRequest {
    /** Nombre de usuario para autenticarse */
    private String username;
    /** Contraseña del usuario (se comparará con el hash almacenado) */
    private String password;
}
