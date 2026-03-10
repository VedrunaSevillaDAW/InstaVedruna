package com.vedruna.publication_service.services;

import java.util.List;
import com.vedruna.publication_service.dto.PublicacionDTO;

public interface PublicacionService {
    PublicacionDTO crearPublicacion(PublicacionDTO publicacionDTO);
    PublicacionDTO obtenerPublicacionPorId(Long id);
    List<PublicacionDTO> obtenerPublicacionesPorUsuario(String userId);
    List<PublicacionDTO> obtenerTodasLasPublicaciones(String userId);
    List<PublicacionDTO> obtenerPublicacionesPorIds(List<Long> ids);
}
