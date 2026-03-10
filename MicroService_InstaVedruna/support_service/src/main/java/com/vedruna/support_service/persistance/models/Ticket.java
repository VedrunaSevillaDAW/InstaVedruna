package com.vedruna.support_service.persistance.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Entidad JPA que representa un Ticket de soporte técnico.
 * Se mapea a la tabla "tickets" en la base de datos.
 * 
 * @Entity - Marca como entidad JPA
 * @Table(name = "tickets") - Nombre de la tabla en la BD
 * @Data - Lombok genera getters, setters, toString(), etc.
 * @NoArgsConstructor - Constructor vacío (requerido por JPA)
 *                    @EntityListeners(AuditingEntityListener.class) - Habilita
 *                    la auditoría automática
 *                    de JPA, permitiendo usar @CreatedDate para registrar la
 *                    fecha de creación.
 */
@Entity
@Table(name = "tickets")
@Data
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Ticket {

    /**
     * Clave primaria autogenerada (AUTO_INCREMENT en MySQL).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * ID del usuario que crea el ticket.
     * Es una referencia al user_service (solo almacena el ID, no la entidad
     * completa).
     */
    @Column(name = "user_id", nullable = false)
    private String userId;

    /**
     * Título o asunto del ticket de soporte.
     * Describe brevemente el problema.
     */
    @Column(name = "asunto", nullable = false)
    private String asunto;

    /**
     * Descripción detallada del problema reportado.
     * Máximo 2000 caracteres.
     */
    @Column(nullable = false, length = 2000)
    private String descripcion;

    /**
     * Estado actual del ticket.
     * Almacenado como STRING en la BD (no como ordinal numérico).
     * Valores posibles: ABIERTO, EN_PROCESO, CERRADO.
     * Por defecto es ABIERTO al crear un ticket nuevo.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private TicketEstado estado = TicketEstado.abierto;

    @Enumerated(EnumType.STRING)
    @Column(name = "prioridad", nullable = false)
    private TicketPrioridad prioridad = TicketPrioridad.media;

    /**
     * Fecha y hora de creación del ticket.
     * Se asigna automáticamente por JPA Auditing (@CreatedDate).
     * No se puede actualizar una vez creado (updatable = false).
     */
    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
