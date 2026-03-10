package com.vedruna.comment_service.exceptions;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Manejador global de excepciones para el servicio de comentarios.
 * 
 * @RestControllerAdvice - Similar a @ControllerAdvice pero específico para APIs
 *                       REST.
 *                       Captura excepciones de todos los controladores y
 *                       devuelve
 *                       respuestas JSON con información del error.
 * 
 *                       Cada método anotado con @ExceptionHandler maneja un
 *                       tipo específico de excepción
 *                       y devuelve una respuesta estandarizada con timestamp,
 *                       tipo de error y mensaje.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de tipo IllegalArgumentException.
     * Se lanza cuando los datos de entrada son inválidos (ej: comentario padre no
     * encontrado).
     * Devuelve un 400 (BAD_REQUEST).
     * 
     * @param ex la excepción capturada
     * @return respuesta JSON con detalles del error
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now()); // Momento del error
        error.put("error", "Petición Incorrecta"); // Tipo de error
        error.put("message", ex.getMessage()); // Descripción del problema
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja cualquier excepción general no capturada por los manejadores
     * específicos.
     * Actúa como red de seguridad, devolviendo siempre un 500
     * (INTERNAL_SERVER_ERROR).
     * No expone detalles internos del error al cliente por seguridad.
     * 
     * @param ex la excepción genérica capturada
     * @return respuesta JSON con mensaje genérico de error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex) {
        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("error", "Error Interno");
        error.put("message", "Ocurrió un error inesperado.");
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
