package com.vedruna.story_service.mappers;

import java.util.stream.Collectors;
import org.springframework.stereotype.Component;
import com.vedruna.story_service.dto.HistoriaDTO;
import com.vedruna.story_service.dto.HistoriaImagenDTO;
import com.vedruna.story_service.persistance.models.Historia;
import com.vedruna.story_service.persistance.models.HistoriaImagen;

@Component
public class HistoriaMapper {

    public HistoriaDTO toDTO(Historia historia) {
        if (historia == null) return null;
        HistoriaDTO dto = new HistoriaDTO();
        dto.setId(historia.getId());
        dto.setUserId(historia.getUserId());
        dto.setCreatedAt(historia.getCreatedAt());
        dto.setImagenes(historia.getImagenes().stream()
                .map(this::toImagenDTO)
                .collect(Collectors.toList()));
        return dto;
    }

    public HistoriaImagenDTO toImagenDTO(HistoriaImagen imagen) {
        if (imagen == null) return null;
        HistoriaImagenDTO dto = new HistoriaImagenDTO();
        dto.setImageUrl(imagen.getImageUrl());
        return dto;
    }
}
