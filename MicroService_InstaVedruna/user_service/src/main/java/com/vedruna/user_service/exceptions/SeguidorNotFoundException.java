package com.vedruna.user_service.exceptions;

/**
 * Excepción personalizada que se lanza cuando no se encuentra una relación de
 * seguimiento.
 * Se usa cuando se intenta eliminar o modificar un seguimiento que no existe.
 */
public class SeguidorNotFoundException extends RuntimeException {
    /**
     * @param message mensaje descriptivo del error
     */
    public SeguidorNotFoundException(String message) {
        super(message);
    }
}
