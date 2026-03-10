package com.vedruna.auth_service.controllers;

import com.vedruna.auth_service.dto.AuthResponse;
import com.vedruna.auth_service.dto.LoginRequest;
import com.vedruna.auth_service.services.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la autenticación de usuarios.
 * 
 * @RestController - Indica que es un controlador REST (respuestas en JSON)
 *                 @RequestMapping("/api/auth") - Prefijo de todas las rutas de
 *                 autenticación
 * @Tag - Etiqueta de Swagger para agrupar los endpoints de autenticación en la
 *      documentación
 * 
 *      Endpoints disponibles:
 *      - POST /api/auth/login → Iniciar sesión y obtener un token JWT
 */
@RestController
@RequestMapping("/api/auth")
@Tag(name = "Autenticación", description = "Endpoints para Login y Registro")
public class AuthController {

    /** Servicio de autenticación inyectado por Spring */
    @Autowired
    private AuthService authService;

    /**
     * POST /api/auth/login
     * Inicia sesión con las credenciales del usuario y devuelve un token JWT.
     * 
     * El cliente envía un JSON con username y password.
     * Si las credenciales son correctas, se devuelve un token JWT en la respuesta.
     * Si son incorrectas, se devuelve un error 401 (UNAUTHORIZED).
     * 
     * @param request objeto LoginRequest con username y password
     * @return ResponseEntity<AuthResponse> con el token JWT (200 OK)
     */
    @Operation(summary = "Iniciar sesión y obtener token JWT")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    // El registro de usuarios se delega al User Service.
    // Si se necesitase un endpoint proxy aquí, se podría añadir:
    // @PostMapping("/register") ...
}
