package com.vedruna.comment_service.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vedruna.comment_service.dto.ComentarioDTO;
import com.vedruna.comment_service.mappers.ComentarioMapper;
import com.vedruna.comment_service.persistance.models.Comentario;
import com.vedruna.comment_service.persistance.repositories.ComentarioRepository;

/**
 * Implementación del servicio de Comentarios.
 * Contiene la lógica de negocio para crear, obtener y eliminar comentarios.
 * 
 * @Service - Registra como bean de servicio de Spring.
 */
@Service
public class ComentarioServiceImpl implements ComentarioService {

    /** Repositorio para acceder a la tabla de comentarios */
    @Autowired
    private ComentarioRepository comentarioRepository;

    /** Mapper para convertir entre entidad Comentario y DTO */
    @Autowired
    private ComentarioMapper comentarioMapper;

    /**
     * Crea un nuevo comentario y lo persiste en la base de datos.
     * Si el DTO incluye un comentarioPadreId, busca el comentario padre
     * y establece la relación antes de guardar.
     * 
     * @Transactional - Este método modifica datos en la BD
     * 
     * @param dto datos del comentario a crear
     * @return DTO del comentario creado
     * @throws IllegalArgumentException si el comentario padre no existe
     */
    @Override
    @Transactional
    public ComentarioDTO crearComentario(ComentarioDTO dto) {
        // Convertir DTO a entidad
        Comentario comentario = comentarioMapper.toEntity(dto);

        // Si es una respuesta a otro comentario, establecer la relación padre-hijo
        if (dto.getComentarioPadreId() != null) {
            Comentario padre = comentarioRepository.findById(dto.getComentarioPadreId())
                    .orElseThrow(() -> new IllegalArgumentException("Comentario padre no encontrado"));
            comentario.setComentarioPadre(padre);
        }

        // Guardar en la BD y convertir a DTO para devolver
        Comentario guardado = comentarioRepository.save(comentario);
        return comentarioMapper.toDTO(guardado);
    }

    /**
     * Obtiene los comentarios de una publicación organizados jerárquicamente.
     * 
     * Primero obtiene todos los comentarios de la publicación (ordenados por fecha
     * desc),
     * luego filtra solo los comentarios raíz (sin padre).
     * El mapper se encarga de anidar las respuestas recursivamente en cada DTO.
     * 
     * @Transactional(readOnly = true) - Solo lectura, optimización de rendimiento
     * 
     * @param publicacionId ID de la publicación
     * @return lista de comentarios raíz con respuestas anidadas
     */
    @Override
    @Transactional(readOnly = true)
    public List<ComentarioDTO> obtenerComentariosPorPublicacion(Long publicacionId) {
        // Obtener todos los comentarios de la publicación
        List<Comentario> todos = comentarioRepository.findAllByPublicacionIdOrderByCreatedAtDesc(publicacionId);

        // Filtrar solo comentarios raíz (sin padre) y convertir a DTO
        // El mapper maneja recursivamente las respuestas anidadas
        return todos.stream()
                .filter(c -> c.getComentarioPadre() == null) // Solo comentarios raíz
                .map(comentarioMapper::toDTO) // Convertir a DTO (con respuestas)
                .collect(Collectors.toList());
    }

    /**
     * Elimina un comentario por su ID.
     * Gracias a CascadeType.ALL en la entidad, las respuestas también se eliminan.
     * 
     * @param id ID del comentario a eliminar
     * @throws RuntimeException si el comentario no existe
     */
    @Override
    @Transactional
    public void eliminarComentario(Long id) {
        // Verificar que el comentario existe antes de eliminar
        if (!comentarioRepository.existsById(id)) {
            throw new RuntimeException("Comentario no encontrado");
        }
        comentarioRepository.deleteById(id);
    }
}
