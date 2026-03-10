package com.vedruna.user_service.persistance.models;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa a un usuario en la base de datos.
 * Se mapea a la tabla "usuarios" en MySQL.
 * 
 * @NoArgsConstructor - Lombok genera un constructor vacío (requerido por JPA)
 * @Data - Lombok genera automáticamente getters, setters, toString(), equals()
 *       y hashCode()
 * @Entity - Marca esta clase como una entidad JPA (se persistirá en base de
 *         datos)
 * @Table(name = "usuarios") - Especifica el nombre de la tabla en la base de
 *             datos
 * 
 *             Implementa Serializable para permitir la serialización del objeto
 *             (necesario para caché y sesiones)
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable {

    /**
     * Clave primaria autogenerada por la base de datos.
     * 
     * @Id - Marca este campo como la clave primaria
     *     @GeneratedValue(IDENTITY) - La base de datos genera el ID automáticamente
     *     (AUTO_INCREMENT en MySQL)
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Identificador único del usuario proveniente de Google (Google ID).
     * Es único y obligatorio, se usa para identificar al usuario en todo el
     * sistema.
     */
    @Column(name = "user_id", nullable = false, unique = true)
    private String userId;

    /**
     * Correo electrónico del usuario (obligatorio).
     */
    @Column(name = "email", nullable = false)
    private String email;

    /**
     * Nombre del usuario (given_name de Google), obligatorio.
     */
    @Column(name = "given_name", nullable = false)
    private String givenName;

    /**
     * URL de la imagen de perfil del usuario (puede ser nulo si no tiene foto).
     */
    @Column(name = "profile_image_url", nullable = true)
    private String profileImageUrl;

    /**
     * Fecha y hora de creación del registro.
     * Se establece automáticamente y no se puede modificar después (updatable =
     * false).
     */
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    /**
     * Método de callback JPA que se ejecuta automáticamente ANTES de insertar el
     * registro en la BD.
     * Establece la fecha de creación al momento actual.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    // Se ha eliminado la relación con dispositivos (UsuarioDispositivo) para este
    // microservicio, ya que esa funcionalidad la gestiona otro servicio.
}
