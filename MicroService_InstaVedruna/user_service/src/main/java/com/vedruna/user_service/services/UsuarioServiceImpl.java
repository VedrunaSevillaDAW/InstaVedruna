package com.vedruna.user_service.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vedruna.user_service.dto.UsuarioDTO;
import com.vedruna.user_service.exceptions.UsuarioNotFoundException;
import com.vedruna.user_service.mappers.UsuarioMapper;
import com.vedruna.user_service.persistance.models.Usuario;
import com.vedruna.user_service.persistance.repositories.UsuarioRepository;

/**
 * Implementación del servicio de Usuarios.
 * Contiene toda la lógica de negocio relacionada con los usuarios.
 * 
 * @Service - Registra esta clase como un bean de servicio de Spring.
 *          Spring la detecta automáticamente y permite inyectarla
 *          con @Autowired.
 */
@Service
public class UsuarioServiceImpl implements UsuarioService {

    /** Repositorio para acceder a la tabla de usuarios en la base de datos */
    @Autowired
    private UsuarioRepository usuarioRepository;

    /** Mapper para convertir entre entidad Usuario y DTO */
    @Autowired
    private UsuarioMapper usuarioMapper;

    /**
     * Busca un usuario por su Google ID y lo devuelve como DTO.
     * 
     * @Transactional(readOnly = true) - Indica que este método solo lee datos (no
     *                         modifica),
     *                         lo cual permite optimizaciones de rendimiento.
     * 
     * @param userId el Google ID del usuario
     * @return DTO con los datos del usuario
     * @throws UsuarioNotFoundException si el usuario no existe en la base de datos
     */
    @Override
    @Transactional(readOnly = true)
    public UsuarioDTO obtenerUsuarioPorGoogleId(String userId) throws UsuarioNotFoundException {
        // Buscar el usuario en la base de datos
        Optional<Usuario> optionalUsuario = usuarioRepository.findByUserId(userId);

        // Si no se encuentra, lanzar excepción
        if (optionalUsuario.isEmpty()) {
            throw new UsuarioNotFoundException("Usuario no encontrado con el ID: " + userId);
        }

        // Convertir la entidad a DTO y devolverlo
        Usuario usuario = optionalUsuario.get();
        return usuarioMapper.toDTO(usuario);
    }

    /**
     * Crea un nuevo usuario. Si ya existe un usuario con el mismo Google ID,
     * devuelve el existente en lugar de crear uno duplicado.
     * 
     * @Transactional - Este método modifica datos (escribe en la BD),
     *                por lo que necesita una transacción completa.
     * 
     * @param usuarioDTO datos del nuevo usuario
     * @return DTO del usuario creado o del existente si ya estaba registrado
     */
    @Override
    @Transactional
    public UsuarioDTO crearUsuario(UsuarioDTO usuarioDTO) {
        // Verificar si el usuario ya existe
        Optional<Usuario> usuarioExistente = usuarioRepository.findByUserId(usuarioDTO.getUserId());

        // Si ya existe, devolver el existente sin crear duplicado
        if (usuarioExistente.isPresent()) {
            return usuarioMapper.toDTO(usuarioExistente.get());
        }

        // Convertir DTO a entidad, guardar en BD y devolver como DTO
        Usuario usuario = usuarioMapper.toEntity(usuarioDTO);
        Usuario savedUsuario = usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(savedUsuario);
    }

    /**
     * Actualiza la URL de la imagen de perfil de un usuario.
     * 
     * @param userId      Google ID del usuario
     * @param nuevaImagen nueva URL de la imagen de perfil
     * @return DTO del usuario con la imagen actualizada
     * @throws UsuarioNotFoundException si el usuario no existe
     */
    @Override
    @Transactional
    public UsuarioDTO actualizarImagenPerfil(String userId, String nuevaImagen) throws UsuarioNotFoundException {
        // Buscar el usuario; si no existe, lanzar excepción
        Usuario usuario = usuarioRepository.findByUserId(userId)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario no encontrado"));

        // Actualizar la imagen y guardar los cambios
        usuario.setProfileImageUrl(nuevaImagen);
        usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(usuario);
    }

    /**
     * Obtiene una lista paginada de usuarios sugeridos para seguir.
     * Excluye al propio usuario y a los que ya sigue con estado ACEPTADO.
     * 
     * @param userId   Google ID del usuario actual
     * @param pageable configuración de paginación (página, tamaño, orden)
     * @return página de usuarios sugeridos como DTOs
     */
    @Override
    @Transactional(readOnly = true)
    public Page<UsuarioDTO> obtenerUsuariosSugeridos(String userId, Pageable pageable) {
        // Consultar usuarios no seguidos y convertir cada uno a DTO
        Page<Usuario> sugerencias = usuarioRepository.encontrarUsuariosNoSeguidos(userId, pageable);
        return sugerencias.map(usuarioMapper::toDTO);
    }

    /**
     * Busca usuarios por nombre (búsqueda parcial e insensible a
     * mayúsculas/minúsculas).
     * Se usa para el buscador de la aplicación.
     * 
     * @param nombre   texto a buscar en el nombre
     * @param pageable configuración de paginación
     * @return página de usuarios que coinciden con la búsqueda
     */
    @Override
    @Transactional(readOnly = true)
    public Page<UsuarioDTO> buscarUsuariosPorNombre(String nombre, Pageable pageable) {
        Page<Usuario> usuarios = usuarioRepository.buscarPorNombre(nombre, pageable);
        return usuarios.map(usuarioMapper::toDTO);
    }

    /**
     * Obtiene la entidad Usuario directamente (no como DTO).
     * Este método es de uso interno entre servicios.
     * 
     * @param userId Google ID del usuario
     * @return entidad Usuario completa
     * @throws UsuarioNotFoundException si el usuario no existe
     */
    @Override
    @Transactional(readOnly = true)
    public Usuario obtenerPorUserId(String userId) {
        return usuarioRepository.findByUserId(userId)
                .orElseThrow(() -> new UsuarioNotFoundException("Usuario con userId " + userId + " no encontrado."));
    }
}
