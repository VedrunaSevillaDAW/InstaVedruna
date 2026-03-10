package com.vedruna.support_service.controllers;

import com.vedruna.support_service.dto.TicketDTO;
import com.vedruna.support_service.persistance.models.TicketEstado;
import com.vedruna.support_service.services.SupportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de tickets de soporte técnico.
 * 
 * @RestController - Indica que es un controlador REST (respuestas en JSON)
 *                 @RequestMapping("/api/support/tickets") - Prefijo de todas
 *                 las rutas de soporte
 * @Tag - Etiqueta de Swagger para agrupar endpoints en la documentación
 * 
 *      Endpoints disponibles:
 *      - POST /api/support/tickets → Crear un ticket
 *      - GET /api/support/tickets/usuario/{id} → Obtener tickets de un usuario
 *      - GET /api/support/tickets/{id} → Obtener ticket por ID
 *      - PUT /api/support/tickets/{id}/status → Actualizar estado de un ticket
 */
@RestController
@RequestMapping({"/api/support/tickets", "/api/tickets"})
@Tag(name = "Soporte", description = "API para la gestión de tickets de soporte")
public class SupportController {

    /** Servicio de soporte inyectado por Spring */
    @Autowired
    private SupportService supportService;

    /**
     * POST /api/support/tickets
     * Crea un nuevo ticket de soporte.
     * El ticket se crea con estado ABIERTO por defecto.
     * 
     * @param ticketDTO datos del ticket (userId, asunto, descripcion)
     * @return DTO del ticket creado con estado 201 (CREATED)
     */
    @Operation(summary = "Crear un nuevo ticket")
    @PostMapping
    public ResponseEntity<TicketDTO> crearTicket(@RequestBody TicketDTO ticketDTO) {
        TicketDTO nuevoTicket = supportService.crearTicket(ticketDTO);
        return new ResponseEntity<>(nuevoTicket, HttpStatus.CREATED);
    }

    /**
     * GET /api/support/tickets/usuario/{userId}
     * Obtiene todos los tickets de soporte creados por un usuario específico.
     * 
     * @param userId ID del usuario
     * @return lista de tickets del usuario con estado 200 (OK)
     */
    @Operation(summary = "Obtener tickets de un usuario")
    @GetMapping({"/usuario/{userId}", "/usuario/{userId}/ordenados"})
    public ResponseEntity<List<TicketDTO>> obtenerTicketsPorUsuario(@PathVariable String userId) {
        List<TicketDTO> tickets = supportService.obtenerTicketsPorUsuario(userId);
        return ResponseEntity.ok(tickets);
    }

    /**
     * GET /api/support/tickets/{id}
     * Obtiene un ticket de soporte específico por su ID.
     * 
     * @param id ID del ticket
     * @return DTO del ticket con estado 200 (OK)
     */
    @Operation(summary = "Obtener ticket por ID")
    @GetMapping("/{id}")
    public ResponseEntity<TicketDTO> obtenerTicketPorId(@PathVariable Long id) {
        TicketDTO ticket = supportService.obtenerTicketPorId(id);
        return ResponseEntity.ok(ticket);
    }

    /**
     * PUT /api/support/tickets/{id}/status?estado=EN_PROCESO
     * Actualiza el estado de un ticket de soporte.
     * Los estados posibles son: abierto, en_proceso, CERRADO.
     * 
     * @param id     ID del ticket a actualizar
     * @param estado nuevo estado (pasado como parámetro de consulta:
     *               ?estado=EN_PROCESO)
     * @return DTO del ticket actualizado con estado 200 (OK)
     */
    @Operation(summary = "Actualizar estado de un ticket")
    @PutMapping("/{id}/status")
    public ResponseEntity<TicketDTO> actualizarEstado(
            @PathVariable Long id,
            @RequestParam TicketEstado estado) {
        TicketDTO ticketActualizado = supportService.actualizarEstadoTicket(id, estado);
        return ResponseEntity.ok(ticketActualizado);
    }
}
