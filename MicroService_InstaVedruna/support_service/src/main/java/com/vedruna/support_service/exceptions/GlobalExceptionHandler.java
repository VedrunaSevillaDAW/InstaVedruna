package com.vedruna.support_service.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Manejador global de excepciones para el servicio de soporte.
 * 
 * @ControllerAdvice - Captura excepciones de forma centralizada en todos los
 *                   controladores.
 *                   Evita tener bloques try-catch repetidos en cada método.
 * 
 *                   Cada método anotado con @ExceptionHandler maneja un tipo
 *                   específico de excepción
 *                   y devuelve una respuesta HTTP con el código de estado
 *                   apropiado.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de tipo RuntimeException.
     * Normalmente se lanzan cuando un recurso no se encuentra (ej: ticket no
     * existe).
     * Devuelve 404 (NOT_FOUND).
     * 
     * @param ex la excepción capturada
     * @return respuesta HTTP con el mensaje de error
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja excepciones de tipo IllegalArgumentException.
     * Se lanzan cuando los datos de entrada son inválidos (ej: campos obligatorios
     * faltantes).
     * Devuelve 400 (BAD_REQUEST).
     * 
     * @param ex la excepción capturada
     * @return respuesta HTTP con el mensaje de error
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier excepción general no capturada por los manejadores
     * específicos.
     * Red de seguridad que devuelve siempre 500 (INTERNAL_SERVER_ERROR).
     * 
     * @param ex la excepción genérica capturada
     * @return respuesta HTTP con mensaje de error genérico
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return new ResponseEntity<>("Error interno del servidor: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
