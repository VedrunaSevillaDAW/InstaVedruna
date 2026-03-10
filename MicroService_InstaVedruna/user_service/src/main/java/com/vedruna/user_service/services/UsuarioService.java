package com.vedruna.user_service.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.vedruna.user_service.dto.UsuarioDTO;
import com.vedruna.user_service.persistance.models.Usuario;

/**
 * Interfaz del servicio de Usuarios.
 * 
 * Define el contrato (los métodos) que debe implementar cualquier clase que
 * gestione
 * la lógica de negocio de los usuarios. Usar interfaces permite desacoplar la
 * lógica
 * de la implementación concreta, facilitando pruebas unitarias y mantenimiento.
 */
public interface UsuarioService {

    /**
     * Obtiene un usuario por su Google ID.
     * 
     * @param userId el Google ID del usuario
     * @return DTO con los datos del usuario
     * @throws UsuarioNotFoundException si el usuario no existe
     */
    UsuarioDTO obtenerUsuarioPorGoogleId(String userId);

    /**
     * Crea un nuevo usuario en el sistema. Si ya existe, devuelve el existente.
     * 
     * @param usuarioDTO datos del usuario a crear
     * @return DTO del usuario creado o existente
     */
    UsuarioDTO crearUsuario(UsuarioDTO usuarioDTO);

    /**
     * Actualiza la imagen de perfil de un usuario.
     * 
     * @param userId      Google ID del usuario
     * @param nuevaImagen nueva URL de la imagen de perfil
     * @return DTO del usuario actualizado
     * @throws UsuarioNotFoundException si el usuario no existe
     */
    UsuarioDTO actualizarImagenPerfil(String userId, String nuevaImagen);

    /**
     * Obtiene sugerencias de usuarios para seguir (usuarios que el usuario actual
     * no sigue todavía).
     * 
     * @param userId   Google ID del usuario actual
     * @param pageable configuración de paginación
     * @return página de usuarios sugeridos
     */
    Page<UsuarioDTO> obtenerUsuariosSugeridos(String userId, Pageable pageable);

    /**
     * Busca usuarios por nombre (búsqueda parcial, sin importar
     * mayúsculas/minúsculas).
     * 
     * @param nombre   texto a buscar en el nombre del usuario
     * @param pageable configuración de paginación
     * @return página de usuarios que coinciden
     */
    Page<UsuarioDTO> buscarUsuariosPorNombre(String nombre, Pageable pageable);

    /**
     * Obtiene la entidad Usuario directamente (no el DTO).
     * Se usa internamente entre servicios cuando se necesita la entidad completa.
     * 
     * @param userId Google ID del usuario
     * @return entidad Usuario
     * @throws UsuarioNotFoundException si el usuario no existe
     */
    Usuario obtenerPorUserId(String userId);
}
