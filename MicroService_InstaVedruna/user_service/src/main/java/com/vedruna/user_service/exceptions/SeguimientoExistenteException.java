package com.vedruna.user_service.exceptions;

/**
 * Excepción personalizada que se lanza cuando se intenta crear una relación de
 * seguimiento
 * que ya existe entre dos usuarios.
 * Evita duplicados en la tabla de seguidores.
 */
public class SeguimientoExistenteException extends RuntimeException {
    /**
     * @param message mensaje descriptivo del error
     */
    public SeguimientoExistenteException(String message) {
        super(message);
    }
}
