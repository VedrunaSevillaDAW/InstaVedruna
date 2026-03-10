package com.vedruna.user_service.persistance.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vedruna.user_service.persistance.models.Estado;
import com.vedruna.user_service.persistance.models.Seguidor;
import com.vedruna.user_service.persistance.models.SeguidorId;

/**
 * Repositorio JPA para la entidad Seguidor.
 * 
 * @Repository - Marca esta interfaz como componente de acceso a datos.
 * 
 *             Extiende JpaRepository<Seguidor, SeguidorId> donde SeguidorId es
 *             la clave primaria compuesta.
 *             Spring Data JPA genera las consultas SQL automáticamente
 *             basándose en el nombre de los métodos.
 */
@Repository
public interface SeguidorRepository extends JpaRepository<Seguidor, SeguidorId> {

    /**
     * Obtiene los seguidores de un usuario (paginados) filtrados por estado.
     * Ejemplo: obtener todos los seguidores ACEPTADOS del usuario "123".
     * 
     * @param seguidoId ID del usuario que es seguido
     * @param estado    estado del seguimiento (PENDIENTE, ACEPTADO, RECHAZADO)
     * @param pageable  configuración de paginación
     * @return página de seguidores
     */
    Page<Seguidor> findByIdSeguidoIdAndEstado(String seguidoId, Estado estado, Pageable pageable);

    /**
     * Obtiene los usuarios que un usuario sigue (paginados) filtrados por estado.
     * Ejemplo: obtener todos los usuarios que el usuario "123" sigue con estado
     * ACEPTADO.
     * 
     * @param seguidorId ID del usuario que sigue
     * @param estado     estado del seguimiento
     * @param pageable   configuración de paginación
     * @return página de seguidos
     */
    Page<Seguidor> findByIdSeguidorIdAndEstado(String seguidorId, Estado estado, Pageable pageable);

    /**
     * Busca una relación de seguimiento específica entre dos usuarios.
     * 
     * @param seguidorId ID del seguidor
     * @param seguidoId  ID del seguido
     * @return Optional con la relación si existe
     */
    Optional<Seguidor> findByIdSeguidorIdAndIdSeguidoId(String seguidorId, String seguidoId);

    /**
     * Verifica si existe una relación de seguimiento entre dos usuarios.
     * 
     * @param seguidorId ID del seguidor
     * @param seguidoId  ID del seguido
     * @return true si la relación existe, false en caso contrario
     */
    boolean existsByIdSeguidorIdAndIdSeguidoId(String seguidorId, String seguidoId);

    /**
     * Elimina la relación de seguimiento entre dos usuarios.
     * Se usa cuando un usuario deja de seguir a otro.
     * 
     * @param seguidorId ID del seguidor
     * @param seguidoId  ID del seguido
     */
    void deleteByIdSeguidorIdAndIdSeguidoId(String seguidorId, String seguidoId);

    /**
     * Cuenta cuántos usuarios sigue un usuario con un estado específico.
     * Ejemplo: contar cuántos usuarios sigo con estado ACEPTADO → mis "seguidos".
     * 
     * @param seguidorId ID del seguidor
     * @param estado     estado del seguimiento
     * @return número de seguidos
     */
    long countByIdSeguidorIdAndEstado(String seguidorId, Estado estado);

    /**
     * Cuenta cuántos seguidores tiene un usuario con un estado específico.
     * Ejemplo: contar cuántos seguidores ACEPTADOS tengo.
     * 
     * @param seguidoId ID del usuario seguido
     * @param estado    estado del seguimiento
     * @return número de seguidores
     */
    long countByIdSeguidoIdAndEstado(String seguidoId, Estado estado);
}
