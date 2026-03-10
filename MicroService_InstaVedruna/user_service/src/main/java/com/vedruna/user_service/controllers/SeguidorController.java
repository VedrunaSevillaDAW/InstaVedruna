package com.vedruna.user_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.vedruna.user_service.dto.SeguidorDTO;
import com.vedruna.user_service.persistance.models.Estado;
import com.vedruna.user_service.services.SeguidorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

/**
 * Controlador REST para la gestión de relaciones de seguimiento entre usuarios.
 * 
 * @RestController - Indica que es un controlador REST (respuestas en JSON)
 *                 @RequestMapping("/api/seguidores") - Prefijo de todas las
 *                 rutas de este controlador
 * 
 *                 Endpoints disponibles:
 *                 - GET /api/seguidores/seguidores/{seguidoId} → Obtener
 *                 seguidores de un usuario
 *                 - GET /api/seguidores/seguidos/{seguidorId} → Obtener
 *                 usuarios seguidos
 *                 - GET /api/seguidores/es-seguidor → Verificar si un usuario
 *                 sigue a otro
 *                 - GET /api/seguidores/contar-seguidores/{id} → Contar
 *                 seguidores
 *                 - GET /api/seguidores/contar-seguidos/{id} → Contar seguidos
 *                 - POST /api/seguidores/seguir → Seguir a un usuario
 *                 - DELETE /api/seguidores/dejar-de-seguir → Dejar de seguir
 *                 - PUT /api/seguidores/aceptar-solicitud → Aceptar solicitud
 *                 de seguimiento
 */
@RestController
@RequestMapping("/api/seguidores")
public class SeguidorController {

    /** Servicio de seguidores inyectado por Spring */
    @Autowired
    private SeguidorService seguidorService;

    /**
     * GET /api/seguidores/seguidores/{seguidoId}?estado=ACEPTADO
     * Obtiene una lista paginada de seguidores de un usuario con un estado
     * específico.
     * 
     * @param seguidoId ID del usuario del que se quieren obtener los seguidores
     * @param estado    estado del seguimiento a filtrar (query param)
     * @param pageable  paginación automática de Spring (page, size, sort)
     * @return página de seguidores como DTOs
     */
    @Operation(summary = "Obtener seguidores", description = "Obtiene una lista paginada de seguidores de un usuario con un estado específico.")
    @GetMapping("/seguidores/{seguidoId}")
    public ResponseEntity<Page<SeguidorDTO>> obtenerSeguidores(
            @Parameter(description = "ID del usuario seguido") @PathVariable String seguidoId,
            @Parameter(description = "Estado del seguimiento") @RequestParam Estado estado,
            Pageable pageable) {
        Page<SeguidorDTO> seguidores = seguidorService.obtenerSeguidores(seguidoId, estado, pageable);
        return new ResponseEntity<>(seguidores, HttpStatus.OK);
    }

    /**
     * GET /api/seguidores/seguidos/{seguidorId}?estado=ACEPTADO
     * Obtiene los usuarios que un usuario sigue, filtrados por estado.
     * 
     * @param seguidorId ID del usuario que sigue
     * @param estado     estado del seguimiento a filtrar
     * @param pageable   paginación
     * @return página de seguidos como DTOs
     */
    @Operation(summary = "Obtener seguidos", description = "Obtiene una lista paginada de usuarios seguidos por un usuario con un estado específico.")
    @GetMapping("/seguidos/{seguidorId}")
    public ResponseEntity<Page<SeguidorDTO>> obtenerSeguidos(
            @Parameter(description = "ID del seguidor") @PathVariable String seguidorId,
            @Parameter(description = "Estado del seguimiento") @RequestParam Estado estado,
            Pageable pageable) {
        Page<SeguidorDTO> seguidos = seguidorService.obtenerSeguidos(seguidorId, estado, pageable);
        return new ResponseEntity<>(seguidos, HttpStatus.OK);
    }

    /**
     * GET /api/seguidores/es-seguidor?seguidorId=X&seguidoId=Y
     * Verifica si un usuario sigue a otro.
     * 
     * @param seguidorId ID del posible seguidor
     * @param seguidoId  ID del posible seguido
     * @return true si la relación existe, false si no
     */
    @Operation(summary = "Verificar seguimiento", description = "Verifica si un usuario sigue a otro.")
    @GetMapping("/es-seguidor")
    public ResponseEntity<Boolean> esSeguidor(
            @Parameter(description = "ID del seguidor") @RequestParam String seguidorId,
            @Parameter(description = "ID del seguido") @RequestParam String seguidoId) {
        boolean esSeguidor = seguidorService.esSeguidor(seguidorId, seguidoId);
        return new ResponseEntity<>(esSeguidor, HttpStatus.OK);
    }

    /**
     * GET /api/seguidores/contar-seguidores/{seguidoId}?estado=ACEPTADO
     * Cuenta el número de seguidores de un usuario con un estado específico.
     * 
     * @param seguidoId ID del usuario seguido
     * @param estado    estado del seguimiento a contar
     * @return número de seguidores (Long)
     */
    @Operation(summary = "Contar seguidores", description = "Cuenta el número de seguidores de un usuario con un estado específico.")
    @GetMapping("/contar-seguidores/{seguidoId}")
    public ResponseEntity<Long> contarSeguidores(
            @Parameter(description = "ID del seguido") @PathVariable String seguidoId,
            @Parameter(description = "Estado del seguimiento") @RequestParam Estado estado) {
        long cantidadSeguidores = seguidorService.contarSeguidores(seguidoId, estado);
        return new ResponseEntity<>(cantidadSeguidores, HttpStatus.OK);
    }

    /**
     * GET /api/seguidores/contar-seguidos/{seguidorId}?estado=ACEPTADO
     * Cuenta el número de usuarios que un usuario sigue con un estado específico.
     * 
     * @param seguidorId ID del usuario seguidor
     * @param estado     estado del seguimiento a contar
     * @return número de seguidos (Long)
     */
    @Operation(summary = "Contar seguidos", description = "Cuenta el número de usuarios seguidos por un usuario con un estado específico.")
    @GetMapping("/contar-seguidos/{seguidorId}")
    public ResponseEntity<Long> contarSeguidos(
            @Parameter(description = "ID del seguidor") @PathVariable String seguidorId,
            @Parameter(description = "Estado del seguimiento") @RequestParam Estado estado) {
        long cantidadSeguidos = seguidorService.contarSeguidos(seguidorId, estado);
        return new ResponseEntity<>(cantidadSeguidos, HttpStatus.OK);
    }

    /**
     * POST /api/seguidores/seguir?seguidorId=X&seguidoId=Y
     * Permite a un usuario seguir a otro. Crea la relación de seguimiento.
     * Si el otro usuario ya le sigue con estado ACEPTADO, se auto-acepta
     * (seguimiento mutuo).
     * 
     * @param seguidorId ID del usuario que quiere seguir
     * @param seguidoId  ID del usuario a seguir
     * @return mensaje de confirmación con estado 201 (CREATED)
     */
    @Operation(summary = "Seguir usuario", description = "Permite a un usuario seguir a otro.")
    @PostMapping("/seguir")
    public ResponseEntity<String> seguirUsuario(
            @Parameter(description = "ID del seguidor") @RequestParam String seguidorId,
            @Parameter(description = "ID del seguido") @RequestParam String seguidoId) {
        seguidorService.seguirUsuario(seguidorId, seguidoId);
        return new ResponseEntity<>("Usuario seguido con éxito.", HttpStatus.CREATED);
    }

    /**
     * DELETE /api/seguidores/dejar-de-seguir?seguidorId=X&seguidoId=Y
     * Permite a un usuario dejar de seguir a otro.
     * Elimina la relación de seguimiento de la base de datos.
     * 
     * @param seguidorId ID del seguidor
     * @param seguidoId  ID del seguido
     * @return mensaje de confirmación con estado 200 (OK)
     */
    @Operation(summary = "Dejar de seguir", description = "Permite a un usuario dejar de seguir a otro.")
    @DeleteMapping("/dejar-de-seguir")
    public ResponseEntity<String> dejarDeSeguir(
            @Parameter(description = "ID del seguidor") @RequestParam String seguidorId,
            @Parameter(description = "ID del seguido") @RequestParam String seguidoId) {
        seguidorService.dejarDeSeguir(seguidorId, seguidoId);
        return new ResponseEntity<>("Dejaste de seguir a este usuario.", HttpStatus.OK);
    }

    /**
     * PUT /api/seguidores/aceptar-solicitud?seguidorId=X&seguidoId=Y
     * Acepta una solicitud de seguimiento pendiente.
     * Cambia el estado de PENDIENTE a ACEPTADO.
     * 
     * @param seguidorId ID del usuario que envió la solicitud
     * @param seguidoId  ID del usuario que acepta la solicitud
     * @return mensaje de confirmación con estado 200 (OK)
     */
    @Operation(summary = "Aceptar solicitud de seguimiento", description = "Permite aceptar una solicitud de seguimiento pendiente.")
    @PutMapping("/aceptar-solicitud")
    public ResponseEntity<String> aceptarSolicitud(
            @Parameter(description = "ID del seguidor") @RequestParam String seguidorId,
            @Parameter(description = "ID del seguido") @RequestParam String seguidoId) {
        seguidorService.aceptarSolicitud(seguidorId, seguidoId);
        return new ResponseEntity<>("Solicitud de seguimiento aceptada.", HttpStatus.OK);
    }
}
