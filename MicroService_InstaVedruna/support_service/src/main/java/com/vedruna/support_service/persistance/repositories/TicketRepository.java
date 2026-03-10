package com.vedruna.support_service.persistance.repositories;

import com.vedruna.support_service.persistance.models.Ticket;
import com.vedruna.support_service.persistance.models.TicketEstado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio JPA para la entidad Ticket.
 * 
 * @Repository - Marca esta interfaz como componente de acceso a datos.
 * 
 *             JpaRepository<Ticket, Long> proporciona automáticamente
 *             operaciones CRUD:
 *             - save(), findById(), findAll(), delete(), count(), existsById(),
 *             etc.
 * 
 *             Además, se definen consultas personalizadas que Spring Data JPA
 *             implementa
 *             automáticamente basándose en la convención de nombres de los
 *             métodos.
 */
@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    /**
     * Obtiene todos los tickets creados por un usuario específico.
     * Spring Data JPA genera automáticamente la consulta:
     * SELECT * FROM tickets WHERE user_id = ?
     * 
     * @param userId ID del usuario
     * @return lista de tickets del usuario
     */
    List<Ticket> findByUserId(String userId);

    /**
     * Obtiene todos los tickets que tienen un estado específico.
     * Útil para filtrar tickets abiertos, en proceso o cerrados.
     * Spring Data JPA genera automáticamente la consulta:
     * SELECT * FROM tickets WHERE estado = ?
     * 
     * @param estado estado del ticket (ABIERTO, EN_PROCESO, CERRADO)
     * @return lista de tickets con el estado indicado
     */
    List<Ticket> findByEstado(TicketEstado estado);
}
