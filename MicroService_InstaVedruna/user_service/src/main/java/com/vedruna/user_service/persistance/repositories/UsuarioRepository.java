package com.vedruna.user_service.persistance.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.vedruna.user_service.persistance.models.Usuario;

/**
 * Repositorio JPA para la entidad Usuario.
 * 
 * @Repository - Marca esta interfaz como un componente de acceso a datos de
 *             Spring.
 * 
 *             Extiende JpaRepository<Usuario, Long>, lo que proporciona
 *             automáticamente métodos CRUD:
 *             - save(), findById(), findAll(), delete(), count(), etc.
 * 
 *             Además, se definen métodos personalizados con consultas JPQL.
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Busca un usuario por su Google ID (userId).
     * Spring Data JPA genera la consulta SQL automáticamente a partir del nombre
     * del método.
     * 
     * @param userId el Google ID del usuario
     * @return Optional con el usuario si existe, o vacío si no se encuentra
     */
    Optional<Usuario> findByUserId(String userId);

    /**
     * Consulta JPQL personalizada que obtiene usuarios que el usuario actual NO
     * sigue todavía.
     * Se usa para la funcionalidad de "sugerencias de usuarios a seguir".
     * 
     * Excluye:
     * - Al propio usuario (u.userId != :userId)
     * - A los usuarios que ya sigue con estado ACEPTADO
     * 
     * @param userId   ID del usuario actual
     * @param pageable configuración de paginación (página, tamaño, orden)
     * @return página de usuarios sugeridos
     */
    @Query("SELECT u FROM Usuario u WHERE u.userId != :userId AND u.userId NOT IN (" +
            "SELECT s.id.seguidoId FROM Seguidor s WHERE s.id.seguidorId = :userId AND s.estado = com.vedruna.user_service.persistance.models.Estado.ACEPTADO)")
    Page<Usuario> encontrarUsuariosNoSeguidos(@Param("userId") String userId, Pageable pageable);

    /**
     * Busca usuarios cuyo nombre contenga el texto proporcionado (búsqueda parcial,
     * sin importar mayúsculas/minúsculas).
     * Se usa para el buscador de usuarios.
     * 
     * @param nombre   texto a buscar dentro del nombre del usuario
     * @param pageable configuración de paginación
     * @return página de usuarios que coinciden con la búsqueda
     */
    @Query("SELECT u FROM Usuario u WHERE LOWER(u.givenName) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    Page<Usuario> buscarPorNombre(@Param("nombre") String nombre, Pageable pageable);
}
