package com.vedruna.publication_service.mappers;

import org.springframework.stereotype.Component;
import com.vedruna.publication_service.dto.PublicacionDTO;
import com.vedruna.publication_service.persistance.models.Publicacion;

@Component
public class PublicacionMapper {

    public PublicacionDTO toDTO(Publicacion publicacion) {
        if (publicacion == null) return null;
        PublicacionDTO dto = new PublicacionDTO();
        dto.setId(publicacion.getId());
        dto.setUserId(publicacion.getUserId());
        dto.setImageUrl(publicacion.getImageUrl());
        dto.setTitulo(publicacion.getTitulo());
        dto.setComentario(publicacion.getComentario());
        dto.setPrivacidad(publicacion.getPrivacidad());
        dto.setCreatedAt(publicacion.getCreatedAt());
        return dto;
    }

    public Publicacion toEntity(PublicacionDTO dto) {
        if (dto == null) return null;
        Publicacion publicacion = new Publicacion();
        publicacion.setId(dto.getId());
        publicacion.setUserId(dto.getUserId());
        publicacion.setImageUrl(dto.getImageUrl());
        publicacion.setTitulo(dto.getTitulo());
        publicacion.setComentario(dto.getComentario());
        publicacion.setPrivacidad(dto.getPrivacidad());
        publicacion.setCreatedAt(dto.getCreatedAt());
        return publicacion;
    }
}
