package com.vedruna.support_service.services;

import com.vedruna.support_service.dto.TicketDTO;
import com.vedruna.support_service.persistance.models.TicketEstado;

import java.util.List;

/**
 * Interfaz del servicio de Soporte Técnico.
 * 
 * Define el contrato de operaciones disponibles para la gestión de tickets.
 * La implementación concreta está en {@link SupportServiceImpl}.
 */
public interface SupportService {

    /**
     * Crea un nuevo ticket de soporte.
     * El ticket se crea con estado ABIERTO por defecto.
     * 
     * @param dto datos del ticket (userId, titulo, descripcion son obligatorios)
     * @return DTO del ticket creado con su ID generado y fecha de creación
     * @throws IllegalArgumentException si faltan datos obligatorios
     */
    TicketDTO crearTicket(TicketDTO dto);

    /**
     * Obtiene todos los tickets de soporte de un usuario específico.
     * 
     * @param userId ID del usuario
     * @return lista de tickets del usuario (puede estar vacía)
     */
    List<TicketDTO> obtenerTicketsPorUsuario(String userId);

    /**
     * Actualiza el estado de un ticket existente.
     * Permite cambiar entre: ABIERTO → EN_PROCESO → CERRADO.
     * 
     * @param ticketId    ID del ticket a actualizar
     * @param nuevoEstado nuevo estado del ticket
     * @return DTO del ticket actualizado
     * @throws RuntimeException si el ticket no existe
     */
    TicketDTO actualizarEstadoTicket(Long ticketId, TicketEstado nuevoEstado);

    /**
     * Obtiene un ticket específico por su ID.
     * 
     * @param ticketId ID del ticket
     * @return DTO del ticket encontrado
     * @throws RuntimeException si el ticket no existe
     */
    TicketDTO obtenerTicketPorId(Long ticketId);
}
