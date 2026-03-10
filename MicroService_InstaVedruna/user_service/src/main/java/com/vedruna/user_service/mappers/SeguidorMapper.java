package com.vedruna.user_service.mappers;

import org.springframework.stereotype.Component;

import com.vedruna.user_service.dto.SeguidorDTO;
import com.vedruna.user_service.persistance.models.Estado;
import com.vedruna.user_service.persistance.models.Seguidor;
import com.vedruna.user_service.persistance.models.SeguidorId;

/**
 * Mapper (convertidor) entre la entidad Seguidor y su DTO (SeguidorDTO).
 * 
 * @Component - Registra esta clase como bean de Spring para inyección de
 *            dependencias.
 * 
 *            Convierte entre la entidad de base de datos (Seguidor) y el objeto
 *            de transferencia (SeguidorDTO).
 */
@Component
public class SeguidorMapper {

    /**
     * Convierte una entidad Seguidor a un DTO SeguidorDTO.
     * Extrae los IDs de la clave compuesta y, si el seguidor tiene datos cargados,
     * también incluye su nombre e imagen de perfil.
     * 
     * @param seguidor la entidad desde la base de datos
     * @return SeguidorDTO con los datos para el cliente
     */
    public SeguidorDTO toDTO(Seguidor seguidor) {
        SeguidorDTO dto = new SeguidorDTO();
        // Extraer IDs de la clave compuesta
        dto.setSeguidorId(seguidor.getId().getSeguidorId());
        dto.setSeguidoId(seguidor.getId().getSeguidoId());
        dto.setEstado(seguidor.getEstado());
        // Si el usuario seguidor fue cargado (no es null por LAZY loading),
        // se añaden su nombre e imagen al DTO
        if (seguidor.getSeguidor() != null) {
            dto.setNombreSeguidor(seguidor.getSeguidor().getGivenName());
            dto.setImagenSeguidor(seguidor.getSeguidor().getProfileImageUrl());
        }
        return dto;
    }

    /**
     * Convierte un DTO SeguidorDTO a una entidad Seguidor.
     * Crea la clave compuesta (SeguidorId) a partir de los IDs del DTO.
     * Si no se especifica un estado, se usa PENDIENTE por defecto.
     * 
     * @param dto los datos recibidos del cliente
     * @return entidad Seguidor lista para persistir
     */
    public Seguidor toEntity(SeguidorDTO dto) {
        Seguidor seguidor = new Seguidor();
        // Crear la clave compuesta con los IDs del seguidor y seguido
        SeguidorId id = new SeguidorId(dto.getSeguidorId(), dto.getSeguidoId());
        seguidor.setId(id);
        // Si no se proporciona estado, por defecto es PENDIENTE
        seguidor.setEstado(dto.getEstado() != null ? dto.getEstado() : Estado.PENDIENTE);

        return seguidor;
    }

}
