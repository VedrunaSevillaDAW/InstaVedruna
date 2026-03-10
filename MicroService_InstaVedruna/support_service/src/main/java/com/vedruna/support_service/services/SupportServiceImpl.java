package com.vedruna.support_service.services;

import com.vedruna.support_service.dto.TicketDTO;
import com.vedruna.support_service.mappers.TicketMapper;
import com.vedruna.support_service.persistance.models.Ticket;
import com.vedruna.support_service.persistance.models.TicketEstado;
import com.vedruna.support_service.persistance.models.TicketPrioridad;
import com.vedruna.support_service.persistance.repositories.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementación del servicio de Soporte Técnico.
 * Contiene la lógica de negocio para la gestión de tickets.
 * 
 * @Service - Registra como bean de servicio de Spring.
 */
@Service
public class SupportServiceImpl implements SupportService {

    /** Repositorio para operaciones CRUD sobre tickets */
    @Autowired
    private TicketRepository ticketRepository;

    /** Mapper para convertir entre entidad Ticket y DTO */
    @Autowired
    private TicketMapper ticketMapper;

    /**
     * Crea un nuevo ticket de soporte.
     * Valida que los datos obligatorios estén presentes y establece el estado
     * inicial a ABIERTO.
     * 
     * @Transactional - Operación de escritura en la BD
     * 
     * @param dto datos del ticket a crear
     * @return DTO del ticket creado con ID y fecha asignados
     * @throws IllegalArgumentException si faltan userId, asunto o descripcion
     */
    @Override
    @Transactional
    public TicketDTO crearTicket(TicketDTO dto) {
        // Validar campos obligatorios
        if (dto.getUserId() == null || dto.getAsunto() == null || dto.getDescripcion() == null) {
            throw new IllegalArgumentException("Datos obligatorios faltantes (userId, asunto, descripcion)");
        }
        // Convertir DTO a entidad
        Ticket ticket = ticketMapper.toEntity(dto);
        ticket.setEstado(TicketEstado.abierto); // Estado inicial siempre es abierto
        // Guardar en la BD
        Ticket guardado = ticketRepository.save(ticket);
        return ticketMapper.toDTO(guardado);
    }

    /**
     * Obtiene todos los tickets de un usuario.
     * 
     * @Transactional(readOnly = true) - Solo lectura, optimización de rendimiento
     * 
     * @param userId ID del usuario
     * @return lista de tickets convertidos a DTO
     */
    @Override
    @Transactional(readOnly = true)
    public List<TicketDTO> obtenerTicketsPorUsuario(String userId) {
        return ticketRepository.findByUserId(userId).stream()
                .map(ticketMapper::toDTO) // Convertir cada entidad a DTO
                .collect(Collectors.toList());
    }

    /**
     * Actualiza el estado de un ticket existente.
     * Busca el ticket por ID, actualiza su estado y lo guarda.
     * 
     * @param ticketId    ID del ticket
     * @param nuevoEstado nuevo estado a asignar
     * @return DTO del ticket actualizado
     * @throws RuntimeException si el ticket no existe
     */
    @Override
    @Transactional
    public TicketDTO actualizarEstadoTicket(Long ticketId, TicketEstado nuevoEstado) {
        // Buscar el ticket o lanzar excepción si no existe
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado con ID: " + ticketId));
        // Actualizar el estado
        ticket.setEstado(nuevoEstado);
        // Guardar cambios
        Ticket guardado = ticketRepository.save(ticket);
        return ticketMapper.toDTO(guardado);
    }

    /**
     * Obtiene un ticket específico por su ID.
     * 
     * @param ticketId ID del ticket
     * @return DTO del ticket encontrado
     * @throws RuntimeException si el ticket no existe
     */
    @Override
    @Transactional(readOnly = true)
    public TicketDTO obtenerTicketPorId(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado con ID: " + ticketId));
        return ticketMapper.toDTO(ticket);
    }
}
