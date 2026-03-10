package com.vedruna.auth_service.exceptions;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Manejador global de excepciones para el auth_service.
 * 
 * @ControllerAdvice - Permite manejar excepciones de forma centralizada en toda
 *                   la aplicación.
 *                   Cualquier excepción lanzada en un controlador se captura
 *                   aquí y se convierte
 *                   en una respuesta HTTP apropiada.
 * 
 *                   Esto evita tener bloques try-catch repetidos en cada
 *                   controlador.
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de tipo RuntimeException.
     * Si el mensaje es "Credenciales inválidas", devuelve 401 (UNAUTHORIZED).
     * Para cualquier otra RuntimeException, devuelve 400 (BAD_REQUEST).
     * 
     * @param ex la excepción capturada
     * @return respuesta HTTP con el mensaje de error y el código de estado
     *         apropiado
     */
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<String> handleRuntimeException(RuntimeException ex) {
        if ("Credenciales inválidas".equals(ex.getMessage())) {
            return new ResponseEntity<>(ex.getMessage(), HttpStatus.UNAUTHORIZED);
        }
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja excepciones de Feign (errores de comunicación con otros
     * microservicios).
     * - Si el servicio remoto devuelve 404, indica que el usuario no fue
     * encontrado.
     * - Para otros errores, indica que hay un problema de comunicación con el
     * microservicio.
     * 
     * @param ex la excepción de Feign capturada
     * @return respuesta HTTP con el mensaje de error apropiado
     */
    @ExceptionHandler(FeignException.class)
    public ResponseEntity<String> handleFeignException(FeignException ex) {
        if (ex.status() == 404) {
            return new ResponseEntity<>("Usuario no encontrado en servicio remoto", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>("Error de comunicación con microservicio: " + ex.getMessage(),
                HttpStatus.SERVICE_UNAVAILABLE);
    }

    /**
     * Maneja cualquier excepción general no capturada por los manejadores
     * anteriores.
     * Actúa como red de seguridad, devolviendo siempre un 500
     * (INTERNAL_SERVER_ERROR).
     * 
     * @param ex la excepción genérica capturada
     * @return respuesta HTTP con mensaje de error interno
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralException(Exception ex) {
        return new ResponseEntity<>("Error interno del servidor: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
