package com.vedruna.auth_service.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.function.Function;

/**
 * Servicio para la gestión de tokens JWT (JSON Web Token).
 * 
 * @Service - Registra esta clase como bean de Spring.
 * 
 *          Se encarga de:
 *          - Generar tokens JWT con los datos del usuario
 *          - Extraer información de tokens existentes (username, claims)
 *          - Firmar tokens con una clave secreta HMAC-SHA
 */
@Service
public class JwtService {

    /**
     * Clave secreta para firmar los tokens JWT.
     * Se lee del archivo application.properties (propiedad jwt.secret).
     * Debe estar codificada en Base64.
     */
    @Value("${jwt.secret}")
    private String secretKey;

    /**
     * Tiempo de expiración del token JWT en milisegundos.
     * Se lee del archivo application.properties (propiedad jwt.expiration).
     */
    @Value("${jwt.expiration}")
    private long jwtExpiration;

    /**
     * Genera un nuevo token JWT para un usuario autenticado.
     * 
     * El token contiene:
     * - subject: el nombre de usuario
     * - claim "role": el rol del usuario (ej: ADMIN, USER)
     * - issuedAt: fecha de emisión (momento actual)
     * - expiration: fecha de expiración (momento actual + jwtExpiration)
     * - firma: con la clave secreta HMAC-SHA
     * 
     * @param username nombre de usuario que será el "subject" del token
     * @param role     rol del usuario que se incluye como claim adicional
     * @return token JWT como String
     */
    public String generateToken(String username, String role) {
        return Jwts.builder()
                .subject(username) // Usuario propietario del token
                .claim("role", role) // Rol del usuario como claim personalizado
                .issuedAt(new Date(System.currentTimeMillis())) // Fecha de emisión
                .expiration(new Date(System.currentTimeMillis() + jwtExpiration)) // Fecha de expiración
                .signWith(getSignInKey()) // Firmar con la clave secreta
                .compact(); // Construir y compactar el token
    }

    /**
     * Obtiene la clave secreta de firma a partir de la cadena Base64 configurada.
     * Decodifica la clave Base64 y genera una SecretKey HMAC-SHA adecuada para
     * firmar tokens.
     * 
     * @return SecretKey para firmar/verificar tokens JWT
     */
    private SecretKey getSignInKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Extrae el nombre de usuario (subject) de un token JWT.
     * 
     * @param token el token JWT del cual extraer el username
     * @return el nombre de usuario contenido en el token
     */
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    /**
     * Extrae un claim específico de un token JWT usando una función extractora.
     * Es un método genérico que permite extraer cualquier claim del token.
     * 
     * @param <T>            tipo del claim a extraer
     * @param token          el token JWT
     * @param claimsResolver función que extrae el claim deseado del objeto Claims
     * @return el valor del claim extraído
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Parsea y verifica un token JWT, extrayendo todos sus claims.
     * Verifica la firma del token con la clave secreta.
     * Si el token es inválido o ha expirado, se lanza una excepción.
     * 
     * @param token el token JWT a parsear
     * @return objeto Claims con todos los datos del token
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSignInKey()) // Verificar la firma con la clave secreta
                .build()
                .parseSignedClaims(token) // Parsear el token firmado
                .getPayload(); // Obtener el payload (claims)
    }
}
