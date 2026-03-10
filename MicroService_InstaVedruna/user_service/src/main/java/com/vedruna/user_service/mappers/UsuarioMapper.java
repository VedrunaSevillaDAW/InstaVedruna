package com.vedruna.user_service.mappers;

import org.springframework.stereotype.Component;

import com.vedruna.user_service.dto.UsuarioDTO;
import com.vedruna.user_service.persistance.models.Usuario;

/**
 * Mapper (convertidor) entre la entidad Usuario y su DTO (UsuarioDTO).
 * 
 * @Component - Registra esta clase como un bean de Spring para que pueda ser
 *            inyectado con @Autowired.
 * 
 *            Los mappers son responsables de convertir entre entidades JPA (que
 *            interactúan con la BD)
 *            y DTOs (que se envían al cliente), manteniendo la separación de
 *            capas.
 */
@Component
public class UsuarioMapper {

    /**
     * Convierte una entidad Usuario a un DTO UsuarioDTO.
     * Se usa cuando se quiere enviar datos del usuario al cliente.
     * 
     * @param usuario la entidad del usuario desde la base de datos
     * @return UsuarioDTO con los datos necesarios para el cliente, o null si el
     *         usuario es null
     */
    public UsuarioDTO toDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return new UsuarioDTO(
                usuario.getUserId(),
                usuario.getEmail(),
                usuario.getGivenName(),
                usuario.getProfileImageUrl());
    }

    /**
     * Convierte un DTO UsuarioDTO a una entidad Usuario.
     * Se usa cuando se reciben datos del cliente para guardarlos en la base de
     * datos.
     * 
     * @param usuarioDTO los datos del usuario recibidos del cliente
     * @return entidad Usuario lista para ser persistida, o null si el DTO es null
     */
    public Usuario toEntity(UsuarioDTO usuarioDTO) {
        if (usuarioDTO == null) {
            return null;
        }
        Usuario usuario = new Usuario();
        usuario.setUserId(usuarioDTO.getUserId());
        usuario.setEmail(usuarioDTO.getEmail());
        usuario.setGivenName(usuarioDTO.getGivenName());
        usuario.setProfileImageUrl(usuarioDTO.getProfileImageUrl());
        return usuario;
    }

}
