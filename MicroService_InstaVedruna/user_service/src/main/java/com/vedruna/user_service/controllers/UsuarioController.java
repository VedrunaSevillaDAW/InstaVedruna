package com.vedruna.user_service.controllers;

import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vedruna.user_service.dto.UsuarioDTO;
import com.vedruna.user_service.exceptions.UsuarioNotFoundException;
import com.vedruna.user_service.services.UsuarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

/**
 * Controlador REST para la gestión de usuarios.
 * 
 * @RestController - Combina @Controller y @ResponseBody: todas las respuestas
 *                 se serializan a JSON automáticamente.
 *                 @RequestMapping("/api/usuarios") - Todas las rutas de este
 *                 controlador empiezan con /api/usuarios.
 * 
 *                 Endpoints disponibles:
 *                 - GET /api/usuarios/{userId} → Obtener usuario por Google ID
 *                 - PUT /api/usuarios/{userId} → Actualizar imagen de perfil
 *                 - POST /api/usuarios → Crear nuevo usuario
 *                 - GET /api/usuarios/{userId}/sugerencias → Obtener
 *                 sugerencias de usuarios para seguir
 *                 - GET /api/usuarios/buscar → Buscar usuarios por nombre
 */
@RestController
@RequestMapping({"/api/usuarios", "/api/users"})
public class UsuarioController {

    /** Logger para registrar eventos y errores en la consola/archivos de log */
    private static final Logger logger = LoggerFactory.getLogger(UsuarioController.class);

    /** Servicio de usuarios inyectado automáticamente por Spring */
    @Autowired
    private UsuarioService usuarioService;

    /**
     * GET /api/usuarios/{userId}
     * Obtiene la información de un usuario a partir de su Google ID.
     * 
     * @Operation y @ApiResponses son anotaciones de Swagger para documentar la API.
     * 
     * @param userId el Google ID del usuario (se extrae de la URL)
     * @return ResponseEntity<UsuarioDTO> con estado 200 si se encuentra, 404 si no
     */
    @Operation(summary = "Obtener un usuario por su Google ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuario encontrado", content = @Content(schema = @Schema(implementation = UsuarioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @GetMapping("/{userId}")
    public ResponseEntity<UsuarioDTO> obtenerUsuarioPorGoogleId(@PathVariable String userId)
            throws UsuarioNotFoundException {
        UsuarioDTO usuarioDTO = usuarioService.obtenerUsuarioPorGoogleId(userId);
        return new ResponseEntity<>(usuarioDTO, HttpStatus.OK);
    }

    /**
     * PUT /api/usuarios/{userId}
     * Actualiza la imagen de perfil de un usuario.
     * El nuevo URL de la imagen se envía en el body como JSON: {"profile_picture":
     * "http://..."}
     * 
     * @param userId Google ID del usuario
     * @param body   mapa con la clave "profile_picture" y el nuevo URL como valor
     * @return ResponseEntity<UsuarioDTO> con el usuario actualizado (200) o 404 si
     *         no existe
     */
    @Operation(summary = "Actualizar imagen de perfil de un usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Imagen actualizada correctamente", content = @Content(schema = @Schema(implementation = UsuarioDTO.class))),
            @ApiResponse(responseCode = "404", description = "Usuario no encontrado")
    })
    @PutMapping("/{userId}")
    public ResponseEntity<UsuarioDTO> actualizarImagenPerfil(
            @PathVariable String userId,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Nuevo URL de imagen de perfil", required = true, content = @Content(schema = @Schema(example = "{\"profile_picture\": \"http://example.com/image.jpg\"}"))) @RequestBody Map<String, String> body)
            throws UsuarioNotFoundException {

        // Extraer el nuevo URL de la imagen del cuerpo de la petición
        String nuevaImagen = body.get("profile_picture");
        UsuarioDTO actualizado = usuarioService.actualizarImagenPerfil(userId, nuevaImagen);
        return new ResponseEntity<>(actualizado, HttpStatus.OK);
    }

    /**
     * POST /api/usuarios
     * Crea un nuevo usuario en el sistema.
     * Si el usuario ya existe (mismo Google ID), devuelve el existente con estado
     * 200.
     * Si es nuevo, lo crea y devuelve con estado 201 (CREATED).
     * 
     * @param usuarioDTO datos del usuario a crear (se recibe como JSON en el body)
     * @return ResponseEntity<UsuarioDTO> con 201 si se creó, o 200 si ya existía
     */
    @Operation(summary = "Crear un nuevo usuario")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Usuario creado correctamente", content = @Content(schema = @Schema(implementation = UsuarioDTO.class))),
            @ApiResponse(responseCode = "200", description = "El usuario ya existía, se devuelve el existente")
    })
    @PostMapping
    public ResponseEntity<UsuarioDTO> crearUsuario(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(description = "Datos del usuario a crear", required = true, content = @Content(schema = @Schema(implementation = UsuarioDTO.class))) @RequestBody UsuarioDTO usuarioDTO) {

        // Registrar los datos recibidos para debugging
        logger.info("Datos recibidos en el POST /api/usuarios: {}", usuarioDTO);

        try {
            // Intentar buscar si el usuario ya existe
            UsuarioDTO usuarioExistente = usuarioService.obtenerUsuarioPorGoogleId(usuarioDTO.getUserId());
            logger.info("El usuario ya existe: en la base de datos, no se registrará nuevamente.");
            return new ResponseEntity<>(usuarioExistente, HttpStatus.OK);
        } catch (UsuarioNotFoundException e) {
            // Si no existe, crearlo
            logger.info("El usuario no existe en la base de datos, se registrará.");
            UsuarioDTO creadoUsuario = usuarioService.crearUsuario(usuarioDTO);
            return new ResponseEntity<>(creadoUsuario, HttpStatus.CREATED);
        }
    }

    /**
     * GET /api/usuarios/{userId}/sugerencias
     * Obtiene una lista paginada de usuarios que el usuario actual no sigue
     * todavía.
     * Se usa para la pantalla de "descubrir" o "sugerencias".
     * 
     * @param userId   Google ID del usuario actual
     * @param pageable paginación automática de Spring (page, size, sort como query
     *                 params)
     * @return página de usuarios sugeridos
     */
    @Operation(summary = "Obtener sugerencias de usuarios para seguir")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Sugerencias encontradas", content = @Content(schema = @Schema(implementation = UsuarioDTO.class)))
    })
    @GetMapping("/{userId}/sugerencias")
    public ResponseEntity<Page<UsuarioDTO>> sugerenciasUsuarios(
            @PathVariable String userId,
            Pageable pageable) {

        Page<UsuarioDTO> sugerencias = usuarioService.obtenerUsuariosSugeridos(userId, pageable);
        return new ResponseEntity<>(sugerencias, HttpStatus.OK);
    }

    /**
     * GET /api/usuarios/buscar?nombre=texto
     * Busca usuarios por nombre (búsqueda parcial e insensible a mayúsculas).
     * 
     * @param nombre   texto a buscar (por defecto vacío, devolvería todos)
     * @param pageable paginación automática de Spring
     * @return página de usuarios que coinciden con la búsqueda
     */
    @Operation(summary = "Buscar usuarios por nombre")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Usuarios encontrados", content = @Content(schema = @Schema(implementation = UsuarioDTO.class)))
    })
    @GetMapping("/buscar")
    public ResponseEntity<Page<UsuarioDTO>> buscarUsuarios(
            @RequestParam(defaultValue = "") String nombre,
            Pageable pageable) {

        Page<UsuarioDTO> usuarios = usuarioService.buscarUsuariosPorNombre(nombre, pageable);
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }
}