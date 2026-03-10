package com.vedruna.support_service.dto;

import com.vedruna.support_service.persistance.models.TicketEstado;
import com.vedruna.support_service.persistance.models.TicketPrioridad;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * DTO (Data Transfer Object) para la transferencia de datos de Tickets de
 * soporte.
 * Se usa para enviar y recibir información de tickets entre el cliente y la
 * API.
 * 
 * @Data - Lombok genera getters, setters, toString(), equals() y hashCode()
 */
@Data
public class TicketDTO {
    /** ID único del ticket (generado por la BD) */
    private Long id;
    /** ID del usuario que creó el ticket */
    private String userId;
    /** Asunto o título del ticket */
    private String asunto;
    /** Descripción detallada del problema */
    private String descripcion;
    /** Estado actual del ticket (abierto, en_proceso, CERRADO) */
    private TicketEstado estado;
    /** Prioridad del ticket (baja, media, alta) */
    private TicketPrioridad prioridad;
    /** Fecha y hora de creación del ticket */
    private LocalDateTime createdAt;
}
