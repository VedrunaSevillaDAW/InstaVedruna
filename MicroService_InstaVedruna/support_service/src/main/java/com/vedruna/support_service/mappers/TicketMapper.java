package com.vedruna.support_service.mappers;

import com.vedruna.support_service.dto.TicketDTO;
import com.vedruna.support_service.persistance.models.Ticket;
import com.vedruna.support_service.persistance.models.TicketPrioridad;
import org.springframework.stereotype.Component;

/**
 * Mapper (convertidor) entre la entidad Ticket y su DTO (TicketDTO).
 * 
 * @Component - Registra como bean de Spring para inyección con @Autowired.
 */
@Component
public class TicketMapper {

    /**
     * Convierte una entidad Ticket a un DTO TicketDTO.
     * Copia todos los campos de la entidad al DTO.
     * 
     * @param ticket la entidad Ticket desde la base de datos
     * @return TicketDTO con los datos del ticket, o null si la entidad es null
     */
    public TicketDTO toDTO(Ticket ticket) {
        if (ticket == null) {
            return null;
        }
        TicketDTO dto = new TicketDTO();
        dto.setId(ticket.getId());
        dto.setUserId(ticket.getUserId());
        dto.setAsunto(ticket.getAsunto());
        dto.setDescripcion(ticket.getDescripcion());
        dto.setEstado(ticket.getEstado());
        dto.setPrioridad(ticket.getPrioridad());
        dto.setCreatedAt(ticket.getCreatedAt());
        return dto;
    }

    /**
     * Convierte un DTO TicketDTO a una entidad Ticket.
     * Copia los campos del DTO a la entidad.
     * El ID normalmente será null al crear un ticket nuevo (lo genera la BD).
     * Si el estado no se especifica en el DTO, se usará el valor por defecto
     * (ABIERTO).
     * 
     * @param dto los datos del ticket recibidos del cliente
     * @return entidad Ticket lista para persistir, o null si el DTO es null
     */
    public Ticket toEntity(TicketDTO dto) {
        if (dto == null) {
            return null;
        }
        Ticket ticket = new Ticket();
        ticket.setId(dto.getId()); // Normalmente null al crear
        ticket.setUserId(dto.getUserId());
        ticket.setAsunto(dto.getAsunto());
        ticket.setDescripcion(dto.getDescripcion());
        // Solo sobreescribir el estado si se proporciona en el DTO
        if (dto.getEstado() != null) {
            ticket.setEstado(dto.getEstado());
        }
        if (dto.getPrioridad() != null) {
            ticket.setPrioridad(dto.getPrioridad());
        }
        return ticket;
    }
}
