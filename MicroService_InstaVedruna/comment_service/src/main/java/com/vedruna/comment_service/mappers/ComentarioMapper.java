package com.vedruna.comment_service.mappers;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.vedruna.comment_service.dto.ComentarioDTO;
import com.vedruna.comment_service.persistance.models.Comentario;

/**
 * Mapper (convertidor) entre la entidad Comentario y su DTO (ComentarioDTO).
 * 
 * @Component - Registra como bean de Spring para inyección con @Autowired.
 * 
 *            Este mapper maneja la conversión recursiva de comentarios con sus
 *            respuestas anidadas,
 *            creando una estructura jerárquica en el DTO.
 */
@Component
public class ComentarioMapper {

    /**
     * Convierte una entidad Comentario a un DTO ComentarioDTO.
     * Si el comentario tiene respuestas, se convierten recursivamente.
     * 
     * @param comentario la entidad desde la base de datos
     * @return ComentarioDTO con los datos y respuestas anidadas
     */
    public ComentarioDTO toDTO(Comentario comentario) {
        if (comentario == null) {
            return null;
        }

        ComentarioDTO dto = new ComentarioDTO();
        dto.setId(comentario.getId());
        dto.setUserId(comentario.getUserId());
        dto.setPublicacionId(comentario.getPublicacionId());
        dto.setTexto(comentario.getTexto());
        dto.setCreatedAt(comentario.getCreatedAt());

        // Si tiene comentario padre, guardar su ID
        if (comentario.getComentarioPadre() != null) {
            dto.setComentarioPadreId(comentario.getComentarioPadre().getId());
        }

        // Mapeo recursivo: convertir cada respuesta de entidad a DTO
        if (comentario.getRespuestas() != null && !comentario.getRespuestas().isEmpty()) {
            List<ComentarioDTO> respuestasDTO = comentario.getRespuestas().stream()
                    .map(this::toDTO) // Llamada recursiva para cada respuesta
                    .collect(Collectors.toList());
            dto.setRespuestas(respuestasDTO);
        } else {
            dto.setRespuestas(Collections.emptyList());
        }

        return dto;
    }

    /**
     * Convierte un DTO ComentarioDTO a una entidad Comentario.
     * Solo asigna campos básicos (userId, publicacionId, texto).
     * Las relaciones complejas (padre, respuestas) se gestionan en el servicio.
     * 
     * @param dto los datos recibidos del cliente
     * @return entidad Comentario básica lista para persistir
     */
    public Comentario toEntity(ComentarioDTO dto) {
        if (dto == null) {
            return null;
        }

        Comentario comentario = new Comentario();
        comentario.setUserId(dto.getUserId());
        comentario.setPublicacionId(dto.getPublicacionId());
        comentario.setTexto(dto.getTexto());

        return comentario;
    }
}
