package com.vedruna.user_service.persistance.models;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Clase que representa la clave primaria compuesta de la entidad Seguidor.
 * 
 * @Embeddable - Indica que esta clase se puede incrustar dentro de otra entidad
 *             como clave primaria compuesta
 * @Data - Lombok genera getters, setters, toString(), etc.
 * @NoArgsConstructor - Lombok genera el constructor vacío (requerido por JPA)
 * 
 *                    La clave compuesta está formada por dos campos:
 *                    - seguidorId: el ID del usuario que sigue a otro
 *                    - seguidoId: el ID del usuario que es seguido
 * 
 *                    Esto garantiza que un usuario no pueda seguir al mismo
 *                    usuario más de una vez.
 */
@Embeddable
@Data
@NoArgsConstructor
public class SeguidorId implements Serializable {

    /** ID del usuario que realiza la acción de seguir */
    @Column(name = "seguidor_id")
    private String seguidorId;

    /** ID del usuario que es seguido */
    @Column(name = "seguido_id")
    private String seguidoId;

    /**
     * Constructor con parámetros para crear la clave compuesta.
     * 
     * @param seguidorId ID del usuario que sigue
     * @param seguidoId  ID del usuario seguido
     */
    public SeguidorId(String seguidorId, String seguidoId) {
        this.seguidorId = seguidorId;
        this.seguidoId = seguidoId;
    }

    /**
     * Sobrescritura de equals() necesaria para que JPA pueda comparar claves
     * compuestas correctamente.
     * Dos SeguidorId son iguales si tienen el mismo seguidorId y seguidoId.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        SeguidorId that = (SeguidorId) o;
        return Objects.equals(seguidorId, that.seguidorId) &&
                Objects.equals(seguidoId, that.seguidoId);
    }

    /**
     * Sobrescritura de hashCode() necesaria junto con equals() para el correcto
     * funcionamiento
     * de colecciones y JPA.
     */
    @Override
    public int hashCode() {
        return Objects.hash(seguidorId, seguidoId);
    }
}
