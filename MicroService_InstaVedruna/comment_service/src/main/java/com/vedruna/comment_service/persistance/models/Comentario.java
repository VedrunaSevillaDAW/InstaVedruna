package com.vedruna.comment_service.persistance.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad JPA que representa un comentario en la base de datos.
 * Se mapea a la tabla "comentarios".
 * 
 * Los comentarios pueden ser:
 * - Comentarios raíz: directamente asociados a una publicación (comentarioPadre
 * = null)
 * - Respuestas: asociados a otro comentario padre (comentarioPadre != null)
 * 
 * Esto permite crear hilos de comentarios anidados.
 * 
 * @NoArgsConstructor - Constructor vacío generado por Lombok (requerido por
 *                    JPA)
 * @Data - Genera getters, setters, toString(), equals() y hashCode()
 * @Entity - Marca como entidad JPA
 * @Table(name = "comentarios") - Nombre de la tabla en la BD
 */
@NoArgsConstructor
@Data
@Entity
@Table(name = "comentarios")
public class Comentario implements Serializable {

    /**
     * Clave primaria autogenerada.
     * AUTO_INCREMENT en MySQL.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * ID del usuario que escribió el comentario.
     * Solo se almacena la referencia (ID), no la entidad completa,
     * ya que los usuarios se gestionan en otro microservicio (user_service).
     */
    @Column(name = "user_id", nullable = false)
    private String userId;

    /**
     * ID de la publicación a la que pertenece el comentario.
     * Se almacena solo el ID para mantener el desacoplamiento entre microservicios.
     */
    @Column(name = "publicacion_id", nullable = false)
    private Long publicacionId;

    /**
     * Contenido textual del comentario.
     * Se almacena como TEXT en la BD para permitir textos largos.
     */
    @Column(name = "comentario", columnDefinition = "TEXT", nullable = false)
    private String texto;

    /**
     * Referencia al comentario padre si este comentario es una respuesta.
     * Si es null, el comentario es un comentario raíz (directamente en la
     * publicación).
     * 
     * FetchType.LAZY: solo se carga cuando se accede explícitamente.
     * 
     * @JsonIgnore: evita recursión infinita al serializar a JSON.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    @JsonIgnore
    private Comentario comentarioPadre;

    /**
     * Lista de respuestas a este comentario.
     * 
     * mappedBy = "comentarioPadre": la relación inversa está en el campo
     * comentarioPadre.
     * CascadeType.ALL: si se elimina este comentario, se eliminan también sus
     * respuestas.
     * FetchType.LAZY: las respuestas se cargan bajo demanda.
     * @JsonInclude(NON_EMPTY): solo se incluye en el JSON si la lista no está
     * vacía.
     */
    @OneToMany(mappedBy = "comentarioPadre", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<Comentario> respuestas;

    /**
     * Fecha y hora de creación del comentario.
     * Se establece automáticamente antes de persistir.
     */
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    /**
     * Callback JPA que se ejecuta antes de insertar el registro.
     * Establece automáticamente la fecha de creación.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
