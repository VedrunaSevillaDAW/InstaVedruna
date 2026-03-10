package com.vedruna.comment_service.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vedruna.comment_service.dto.ComentarioDTO;
import com.vedruna.comment_service.services.ComentarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST para la gestión de comentarios.
 * 
 * @RestController - Indica que es un controlador REST (respuestas en JSON)
 *                 @RequestMapping("/api/comentarios") - Prefijo de todas las
 *                 rutas de comentarios
 * @Tag - Etiqueta de Swagger para agrupar endpoints en la documentación
 * 
 *      Endpoints disponibles:
 *      - POST /api/comentarios → Crear un comentario
 *      - GET /api/comentarios/publicacion/{id} → Obtener comentarios de una
 *      publicación
 *      - DELETE /api/comentarios/{id} → Eliminar un comentario
 */
@RestController
@RequestMapping("/api/comentarios")
@Tag(name = "Comentarios", description = "API de gestión de comentarios")
public class ComentarioController {

    /** Servicio de comentarios inyectado por Spring */
    @Autowired
    private ComentarioService comentarioService;

    /**
     * POST /api/comentarios
     * Crea un nuevo comentario para una publicación.
     * Si se incluye comentarioPadreId en el body, se crea como respuesta a otro
     * comentario.
     * 
     * @param comentarioDTO datos del comentario (userId, publicacionId, texto,
     *                      comentarioPadreId)
     * @return DTO del comentario creado con estado 201 (CREATED)
     */
    @Operation(summary = "Crear un comentario", description = "Crea un nuevo comentario para una publicación.")
    @PostMapping
    public ResponseEntity<ComentarioDTO> crearComentario(@RequestBody ComentarioDTO comentarioDTO) {
        ComentarioDTO creado = comentarioService.crearComentario(comentarioDTO);
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    /**
     * GET /api/comentarios/publicacion/{publicacionId}
     * Obtiene todos los comentarios de una publicación organizados jerárquicamente.
     * Devuelve comentarios raíz con sus respuestas anidadas.
     * 
     * @param publicacionId ID de la publicación
     * @return lista de comentarios con estado 200 (OK)
     */
    @Operation(summary = "Obtener comentarios de una publicación", description = "Devuelve una lista jerárquica de comentarios.")
    @GetMapping("/publicacion/{publicacionId}")
    public ResponseEntity<List<ComentarioDTO>> obtenerComentarios(@PathVariable Long publicacionId) {
        List<ComentarioDTO> comentarios = comentarioService.obtenerComentariosPorPublicacion(publicacionId);
        return new ResponseEntity<>(comentarios, HttpStatus.OK);
    }

    /**
     * DELETE /api/comentarios/{id}
     * Elimina un comentario por su ID. También elimina sus respuestas (cascade).
     * 
     * @param id ID del comentario a eliminar
     * @return respuesta vacía con estado 204 (NO_CONTENT)
     */
    @Operation(summary = "Eliminar un comentario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarComentario(@PathVariable Long id) {
        comentarioService.eliminarComentario(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
