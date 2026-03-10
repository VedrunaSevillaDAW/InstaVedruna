package com.vedruna.user_service.exceptions;

/**
 * Excepción personalizada que se lanza cuando no se encuentra un usuario en la
 * base de datos.
 * Extiende RuntimeException para que no sea necesario declararla con throws en
 * la firma del método.
 * 
 * Se usa en los servicios cuando se busca un usuario por su ID y no existe.
 */
public class UsuarioNotFoundException extends RuntimeException {
    /**
     * Constructor que recibe el mensaje de error descriptivo.
     * 
     * @param message mensaje que explica por qué no se encontró el usuario
     */
    public UsuarioNotFoundException(String message) {
        super(message);
    }
}
