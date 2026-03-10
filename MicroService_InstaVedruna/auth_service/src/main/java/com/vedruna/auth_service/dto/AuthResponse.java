package com.vedruna.auth_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO de respuesta de autenticación.
 * Contiene el token JWT generado después de un login exitoso.
 * 
 * @Data - Lombok genera getters, setters, toString(), etc.
 * @AllArgsConstructor - Constructor con todos los campos
 */
@Data
@AllArgsConstructor
public class AuthResponse {
    /** Token JWT generado para el usuario autenticado */
    private String token;
}
