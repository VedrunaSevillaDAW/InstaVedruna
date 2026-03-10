package com.vedruna.comment_service.dto;

import java.time.LocalDateTime;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) para transferir datos de comentarios entre cliente
 * y servidor.
 * 
 * Incluye los datos del comentario y una lista de respuestas anidadas,
 * permitiendo representar hilos completos de comentarios.
 * 
 * @Data - Lombok genera getters, setters, toString(), etc.
 * @NoArgsConstructor - Constructor sin argumentos
 */
@Data
@NoArgsConstructor
@Schema(description = "DTO que representa un comentario")
public class ComentarioDTO {

    /** ID único del comentario (generado por la BD) */
    @Schema(description = "ID único del comentario", example = "1")
    private Long id;

    /** ID del usuario que escribió el comentario */
    @Schema(description = "ID del usuario autor", example = "google-oauth2|123456")
    private String userId;

    /** ID de la publicación a la que pertenece el comentario */
    @Schema(description = "ID de la publicación asociada", example = "10")
    private Long publicacionId;

    /** Texto/contenido del comentario */
    @Schema(description = "Contenido del comentario", example = "¡Qué buena foto!")
    private String texto;

    /** Fecha y hora de creación del comentario */
    @Schema(description = "Fecha de creación")
    private LocalDateTime createdAt;

    /**
     * ID del comentario padre (null si es un comentario raíz, con valor si es una
     * respuesta)
     */
    @Schema(description = "ID del comentario padre si es una respuesta", example = "null")
    private Long comentarioPadreId;

    /** Lista de respuestas a este comentario (estructura jerárquica/anidada) */
    @Schema(description = "Lista de respuestas a este comentario")
    private List<ComentarioDTO> respuestas;
}
