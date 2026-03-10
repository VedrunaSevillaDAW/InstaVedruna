package com.vedruna.user_service.persistance.models;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa la relación de seguimiento entre dos usuarios.
 * Se mapea a la tabla "seguidores" en la base de datos.
 * 
 * Cada registro indica que un usuario (seguidor) sigue a otro usuario
 * (seguido),
 * con un estado que puede ser PENDIENTE, ACEPTADO o RECHAZADO.
 * 
 * @NoArgsConstructor - Constructor vacío generado por Lombok (requerido por
 *                    JPA)
 * @Data - Genera automáticamente getters, setters, toString(), equals() y
 *       hashCode()
 * @Entity - Marca como entidad JPA persistible
 * @Table(name = "seguidores") - Nombre de la tabla en la base de datos
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "seguidores")
public class Seguidor implements Serializable {

    /**
     * Clave primaria compuesta formada por (seguidor_id, seguido_id).
     * 
     * @EmbeddedId indica que la clave primaria está definida en la clase
     *             SeguidorId.
     */
    @EmbeddedId
    private SeguidorId id;

    /**
     * Relación Many-to-One con el usuario que realiza la acción de seguir.
     * FetchType.LAZY: solo se carga de la BD cuando se accede explícitamente (mejor
     * rendimiento).
     * insertable/updatable = false: la columna ya está gestionada por la clave
     * compuesta (SeguidorId).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seguidor_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private Usuario seguidor;

    /**
     * Relación Many-to-One con el usuario que es seguido.
     * FetchType.LAZY: carga perezosa para mejor rendimiento.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seguido_id", referencedColumnName = "user_id", insertable = false, updatable = false)
    private Usuario seguido;

    /**
     * Estado actual de la relación de seguimiento (PENDIENTE, ACEPTADO o
     * RECHAZADO).
     * 
     * @Enumerated(EnumType.STRING) guarda el nombre del enum como texto en la BD
     *                              (no como número).
     *                              Por defecto se establece como PENDIENTE al crear
     *                              la relación.
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado = Estado.PENDIENTE;

    /**
     * Fecha y hora en que se creó la relación de seguimiento.
     */
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    /**
     * Callback JPA que se ejecuta antes de insertar el registro en la BD.
     * Establece automáticamente la fecha de creación.
     */
    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    /**
     * Constructor que permite crear un seguidor con su clave compuesta y un estado
     * específico.
     * 
     * @param id     clave compuesta (seguidorId + seguidoId)
     * @param estado estado inicial de la relación (PENDIENTE, ACEPTADO, RECHAZADO)
     */
    public Seguidor(SeguidorId id, Estado estado) {
        this.id = id;
        this.estado = estado;
    }

}
