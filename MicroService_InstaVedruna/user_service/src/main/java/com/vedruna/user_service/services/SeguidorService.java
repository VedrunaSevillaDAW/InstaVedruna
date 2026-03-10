package com.vedruna.user_service.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.vedruna.user_service.dto.SeguidorDTO;
import com.vedruna.user_service.persistance.models.Estado;

/**
 * Interfaz del servicio de Seguidores.
 * 
 * Define el contrato para la lógica de negocio del sistema de seguimiento entre
 * usuarios.
 * Incluye operaciones para seguir, dejar de seguir, aceptar solicitudes y
 * consultar relaciones.
 */
public interface SeguidorService {

    /**
     * Obtiene los seguidores de un usuario filtrados por estado (paginado).
     * 
     * @param seguidoId ID del usuario seguido
     * @param estado    estado del seguimiento (PENDIENTE, ACEPTADO, RECHAZADO)
     * @param pageable  configuración de paginación
     * @return página de seguidores como DTOs
     */
    Page<SeguidorDTO> obtenerSeguidores(String seguidoId, Estado estado, Pageable pageable);

    /**
     * Obtiene los usuarios que un usuario sigue filtrados por estado (paginado).
     * 
     * @param seguidorId ID del usuario que sigue
     * @param estado     estado del seguimiento
     * @param pageable   configuración de paginación
     * @return página de seguidos como DTOs
     */
    Page<SeguidorDTO> obtenerSeguidos(String seguidorId, Estado estado, Pageable pageable);

    /**
     * Verifica si un usuario sigue a otro.
     * 
     * @param seguidorId ID del posible seguidor
     * @param seguidoId  ID del posible seguido
     * @return true si la relación existe, false en caso contrario
     */
    boolean esSeguidor(String seguidorId, String seguidoId);

    /**
     * Cuenta cuántos seguidores tiene un usuario con un estado específico.
     * 
     * @param seguidoId ID del usuario seguido
     * @param estado    estado del seguimiento
     * @return número de seguidores
     */
    long contarSeguidores(String seguidoId, Estado estado);

    /**
     * Cuenta cuántos usuarios sigue un usuario con un estado específico.
     * 
     * @param seguidorId ID del usuario seguidor
     * @param estado     estado del seguimiento
     * @return número de seguidos
     */
    long contarSeguidos(String seguidorId, Estado estado);

    /**
     * Permite a un usuario seguir a otro. Crea una nueva relación de seguimiento.
     * 
     * @param seguidorId ID del usuario que quiere seguir
     * @param seguidoId  ID del usuario a seguir
     */
    void seguirUsuario(String seguidorId, String seguidoId);

    /**
     * Permite a un usuario dejar de seguir a otro. Elimina la relación de
     * seguimiento.
     * 
     * @param seguidorId ID del seguidor
     * @param seguidoId  ID del seguido
     */
    void dejarDeSeguir(String seguidorId, String seguidoId);

    /**
     * Acepta una solicitud de seguimiento pendiente, cambiando su estado a
     * ACEPTADO.
     * 
     * @param seguidorId ID del usuario que envió la solicitud
     * @param seguidoId  ID del usuario que acepta la solicitud
     */
    void aceptarSolicitud(String seguidorId, String seguidoId);
}
