package com.vedruna.auth_service.services;

import com.vedruna.auth_service.client.UserClient;
import com.vedruna.auth_service.dto.AuthResponse;
import com.vedruna.auth_service.dto.LoginRequest;
import com.vedruna.auth_service.dto.UserDTO;
import com.vedruna.auth_service.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Servicio de autenticación que gestiona el proceso de login.
 * 
 * @Service - Registra esta clase como bean de servicio de Spring.
 * 
 *          Flujo de autenticación:
 *          1. Recibe las credenciales del usuario (username + password)
 *          2. Busca el usuario en el user_service a través del cliente Feign
 *          3. Verifica la contraseña comparando con el hash almacenado (BCrypt)
 *          4. Si las credenciales son válidas, genera un token JWT
 *          5. Devuelve el token JWT al cliente
 */
@Service
public class AuthService {

    /** Cliente Feign para comunicarse con el microservicio de usuarios */
    @Autowired
    private UserClient userClient;

    /** Codificador de contraseñas para verificar el hash BCrypt */
    @Autowired
    private PasswordEncoder passwordEncoder;

    /** Servicio para generar tokens JWT */
    @Autowired
    private JwtService jwtService;

    /**
     * Procesa una petición de login y devuelve un token JWT si las credenciales son
     * válidas.
     * 
     * @param request objeto con username y password enviados por el cliente
     * @return AuthResponse con el token JWT generado
     * @throws RuntimeException si el usuario no existe o las credenciales son
     *                          inválidas
     */
    public AuthResponse login(LoginRequest request) {
        // Paso 1: Buscar el usuario en el User Service via Feign
        UserDTO user = null;
        try {
            user = userClient.getUserByUsername(request.getUsername());
        } catch (Exception e) {
            // Si el usuario no existe en el user_service o hay error de comunicación
            throw new RuntimeException("Usuario no encontrado o error en servicio de usuarios");
        }

        // Verificar que el usuario fue encontrado
        if (user == null) {
            throw new RuntimeException("Usuario no encontrado");
        }

        // Paso 2: Validar la contraseña comparando con el hash BCrypt almacenado
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // Paso 3: Generar el token JWT con el username y rol del usuario
        String token = jwtService.generateToken(user.getUsername(), user.getRole());

        // Devolver la respuesta con el token
        return new AuthResponse(token);
    }
}
