package com.vedruna.user_service.dto;

import com.vedruna.user_service.persistance.models.Estado;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO (Data Transfer Object) que representa la relación de seguimiento entre
 * dos usuarios.
 * 
 * Contiene los IDs del seguidor y del seguido, el estado de la relación,
 * y datos adicionales del seguidor (nombre e imagen) para mostrar en la
 * interfaz.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO que representa la relación de seguimiento entre usuarios")
public class SeguidorDTO {

    /** ID del usuario que realiza la acción de seguir */
    @Schema(description = "ID del usuario que sigue", example = "158684916549646")
    private String seguidorId;

    /** ID del usuario que es seguido */
    @Schema(description = "ID del usuario seguido", example = "1781651641649")
    private String seguidoId;

    /** Estado actual de la relación: PENDIENTE, ACEPTADO o RECHAZADO */
    @Schema(description = "Estado de la relación de seguimiento")
    private Estado estado;

    /**
     * Nombre del usuario seguidor (para mostrar en la UI sin hacer otra consulta)
     */
    @Schema(description = "Nombre del seguidor", example = "Moisés Pastrana")
    private String nombreSeguidor;

    /** URL de la imagen de perfil del seguidor */
    @Schema(description = "URL de la imagen del seguidor", example = "https://example.com/profile.jpg")
    private String imagenSeguidor;
}
