package com.vedruna.comment_service.persistance.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vedruna.comment_service.persistance.models.Comentario;

/**
 * Repositorio JPA para la entidad Comentario.
 * 
 * @Repository - Marca esta interfaz como componente de acceso a datos.
 * 
 *             JpaRepository<Comentario, Long> proporciona automáticamente:
 *             - save(), findById(), findAll(), delete(), count(), existsById(),
 *             etc.
 * 
 *             Además, se definen métodos personalizados que Spring Data JPA
 *             implementa
 *             automáticamente basándose en la convención de nombres.
 */
@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, Long> {

    /**
     * Obtiene todos los comentarios de una publicación específica.
     * 
     * @param publicacionId ID de la publicación
     * @return lista de comentarios (raíz y respuestas)
     */
    List<Comentario> findAllByPublicacionId(Long publicacionId);

    /**
     * Obtiene todos los comentarios de una publicación ordenados por fecha de
     * creación (más recientes primero).
     * Se usa para mostrar los comentarios en orden cronológico inverso.
     * 
     * @param publicacionId ID de la publicación
     * @return lista de comentarios ordenados por fecha descendente
     */
    List<Comentario> findAllByPublicacionIdOrderByCreatedAtDesc(Long publicacionId);

    /**
     * Obtiene todas las respuestas a un comentario padre específico.
     * Spring Data JPA navega la relación comentarioPadre.id automáticamente.
     * 
     * @param comentarioPadreId ID del comentario padre
     * @return lista de respuestas al comentario padre
     */
    List<Comentario> findAllByComentarioPadreId(Long comentarioPadreId);
}
