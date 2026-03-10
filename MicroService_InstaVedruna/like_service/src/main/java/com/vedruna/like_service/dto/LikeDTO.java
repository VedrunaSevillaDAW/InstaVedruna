package com.vedruna.like_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LikeDTO {
    private String userId;
    private Long publicacionId;
    private Long id; // Alias para publicacionId (Requerido por VirtualizedList en React Native)
    private String imageUrl; // URL de la imagen de la publicación (Requerido por ProfileScreen)

    public LikeDTO(String userId, Long publicacionId) {
        this.userId = userId;
        this.publicacionId = publicacionId;
        this.id = publicacionId;
    }
}
