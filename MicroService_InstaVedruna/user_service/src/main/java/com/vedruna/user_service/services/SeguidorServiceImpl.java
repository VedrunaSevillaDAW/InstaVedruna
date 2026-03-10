package com.vedruna.user_service.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vedruna.user_service.dto.SeguidorDTO;
import com.vedruna.user_service.exceptions.SeguidorNotFoundException;
import com.vedruna.user_service.exceptions.SeguimientoExistenteException;
import com.vedruna.user_service.mappers.SeguidorMapper;
import com.vedruna.user_service.persistance.models.Estado;
import com.vedruna.user_service.persistance.models.Seguidor;
import com.vedruna.user_service.persistance.models.SeguidorId;
import com.vedruna.user_service.persistance.repositories.SeguidorRepository;

/**
 * Implementación del servicio de Seguidores.
 * Contiene toda la lógica de negocio del sistema de seguimiento entre usuarios.
 * 
 * @Service - Registra esta clase como bean de servicio de Spring.
 */
@Service
public class SeguidorServiceImpl implements SeguidorService {

    /** Repositorio para acceder a la tabla de seguidores */
    @Autowired
    private SeguidorRepository seguidorRepository;

    /** Mapper para convertir entre entidad Seguidor y DTO */
    @Autowired
    private SeguidorMapper seguidorMapper;

    // TODO: Inyectar servicio de notificaciones via Mensajería (Kafka/Rabbit) o
    // Feign Client para notificar al usuario seguido cuando recibe una solicitud.
    // @Autowired
    // private NotificacionService notificacionService;

    /**
     * Obtiene los seguidores de un usuario filtrados por estado.
     * Consulta la BD y convierte cada resultado a DTO.
     * 
     * @param seguidoId ID del usuario seguido
     * @param estado    estado del seguimiento a filtrar
     * @param pageable  configuración de paginación
     * @return página de seguidores como DTOs
     */
    @Override
    public Page<SeguidorDTO> obtenerSeguidores(String seguidoId, Estado estado, Pageable pageable) {
        return seguidorRepository
                .findByIdSeguidoIdAndEstado(seguidoId, estado, pageable)
                .map(seguidorMapper::toDTO); // Convierte cada Seguidor a SeguidorDTO usando referencia a método
    }

    /**
     * Obtiene los usuarios que un usuario sigue, filtrados por estado.
     * 
     * @Transactional(readOnly = true) - Optimización: indica que solo se leen
     *                         datos.
     */
    @Override
    @Transactional(readOnly = true)
    public Page<SeguidorDTO> obtenerSeguidos(String seguidorId, Estado estado, Pageable pageable) {
        return seguidorRepository
                .findByIdSeguidorIdAndEstado(seguidorId, estado, pageable)
                .map(seguidorMapper::toDTO);
    }

    /**
     * Verifica si existe una relación de seguimiento entre dos usuarios.
     * 
     * @param seguidorId ID del posible seguidor
     * @param seguidoId  ID del posible seguido
     * @return true si la relación existe (sin importar el estado)
     */
    @Transactional(readOnly = true)
    @Override
    public boolean esSeguidor(String seguidorId, String seguidoId) {
        return seguidorRepository.findByIdSeguidorIdAndIdSeguidoId(seguidorId, seguidoId).isPresent();
    }

    /**
     * Cuenta los seguidores de un usuario con un estado específico.
     */
    @Override
    @Transactional(readOnly = true)
    public long contarSeguidores(String seguidoId, Estado estado) {
        return seguidorRepository.countByIdSeguidoIdAndEstado(seguidoId, estado);
    }

    /**
     * Cuenta los usuarios que un usuario sigue con un estado específico.
     */
    @Override
    @Transactional(readOnly = true)
    public long contarSeguidos(String seguidorId, Estado estado) {
        return seguidorRepository.countByIdSeguidorIdAndEstado(seguidorId, estado);
    }

    /**
     * Permite a un usuario seguir a otro.
     * 
     * Lógica:
     * 1. No permite seguirse a sí mismo (lanza IllegalArgumentException)
     * 2. Verifica que no exista ya una relación (lanza
     * SeguimientoExistenteException)
     * 3. Si el usuario seguido ya sigue al seguidor (relación inversa) con estado
     * ACEPTADO,
     * la nueva relación se crea directamente como ACEPTADA (seguimiento mutuo)
     * 4. Si no, se crea como PENDIENTE (requiere aprobación)
     * 
     * @Transactional - Este método modifica datos en la BD
     */
    @Override
    @Transactional
    public void seguirUsuario(String seguidorId, String seguidoId) {
        // Validación: no permitir seguirse a sí mismo
        if (seguidorId.equals(seguidoId)) {
            throw new IllegalArgumentException("No puedes seguirte a ti mismo");
        }

        // Verificar que no exista ya la relación de seguimiento
        Optional<Seguidor> existente = seguidorRepository.findByIdSeguidorIdAndIdSeguidoId(seguidorId, seguidoId);
        if (existente.isPresent()) {
            throw new SeguimientoExistenteException("Ya existe una relación de seguimiento entre estos usuarios.");
        }

        // Comprobar si existe la relación inversa (el seguido ya sigue al seguidor)
        Optional<Seguidor> inversa = seguidorRepository.findByIdSeguidorIdAndIdSeguidoId(seguidoId, seguidorId);

        // Si la relación inversa existe y está aceptada, auto-aceptar (seguimiento
        // mutuo)
        Estado estado = Estado.PENDIENTE;
        if (inversa.isPresent() && inversa.get().getEstado() == Estado.ACEPTADO) {
            estado = Estado.ACEPTADO;
        }

        // Crear y guardar la nueva relación de seguimiento
        Seguidor nuevo = new Seguidor(new SeguidorId(seguidorId, seguidoId), estado);
        seguidorRepository.save(nuevo);

        // TODO: Enviar notificación al usuario seguido cuando la solicitud está
        // pendiente
        if (estado == Estado.PENDIENTE) {
            // Aquí se integraría con el servicio de notificaciones (Kafka, Rabbit, Feign,
            // etc.)
        }
    }

    /**
     * Permite a un usuario dejar de seguir a otro.
     * Elimina la relación de seguimiento de la base de datos.
     * 
     * @throws SeguidorNotFoundException si no existe la relación de seguimiento
     */
    @Override
    @Transactional
    public void dejarDeSeguir(String seguidorId, String seguidoId) {
        // Verificar que la relación existe antes de intentar eliminarla
        if (!seguidorRepository.existsByIdSeguidorIdAndIdSeguidoId(seguidorId, seguidoId)) {
            throw new SeguidorNotFoundException("No se encontró el seguimiento para eliminar.");
        }
        // Eliminar la relación de la base de datos
        seguidorRepository.deleteByIdSeguidorIdAndIdSeguidoId(seguidorId, seguidoId);
    }

    /**
     * Acepta una solicitud de seguimiento pendiente.
     * Cambia el estado de la relación de PENDIENTE a ACEPTADO.
     * 
     * @throws SeguidorNotFoundException si no existe la solicitud de seguimiento
     */
    @Override
    @Transactional
    public void aceptarSolicitud(String seguidorId, String seguidoId) {
        // Buscar la relación de seguimiento
        Optional<Seguidor> optional = seguidorRepository.findByIdSeguidorIdAndIdSeguidoId(seguidorId, seguidoId);
        if (optional.isPresent()) {
            // Cambiar el estado a ACEPTADO y guardar
            Seguidor seguidor = optional.get();
            seguidor.setEstado(Estado.ACEPTADO);
            seguidorRepository.save(seguidor);
        } else {
            throw new SeguidorNotFoundException("No existe ninguna solicitud de seguimiento pendiente.");
        }
    }
}
