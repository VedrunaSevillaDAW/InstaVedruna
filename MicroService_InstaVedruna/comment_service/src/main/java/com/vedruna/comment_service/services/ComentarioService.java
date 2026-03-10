package com.vedruna.comment_service.services;

import java.util.List;

import com.vedruna.comment_service.dto.ComentarioDTO;

/**
 * Interfaz del servicio de Comentarios.
 * 
 * Define el contrato para la lógica de negocio de los comentarios.
 * Permite crear, obtener y eliminar comentarios.
 */
public interface ComentarioService {

    /**
     * Crea un nuevo comentario.
     * Si el DTO incluye un comentarioPadreId, el comentario se crea como respuesta
     * a otro comentario existente.
     * 
     * @param comentarioDTO datos del comentario a crear
     * @return DTO del comentario creado con su ID generado
     */
    ComentarioDTO crearComentario(ComentarioDTO comentarioDTO);

    /**
     * Obtiene los comentarios de una publicación.
     * Devuelve solo los comentarios raíz (sin padre), con sus respuestas anidadas
     * en el DTO.
     * Esto permite mostrar la estructura jerárquica de hilos de comentarios.
     * 
     * @param publicacionId ID de la publicación
     * @return lista de comentarios raíz con respuestas anidadas
     */
    List<ComentarioDTO> obtenerComentariosPorPublicacion(Long publicacionId);

    /**
     * Elimina un comentario por su ID.
     * Si el comentario tiene respuestas, también se eliminan (CascadeType.ALL).
     * 
     * @param id ID del comentario a eliminar
     * @throws RuntimeException si el comentario no existe
     */
    void eliminarComentario(Long id);
}
