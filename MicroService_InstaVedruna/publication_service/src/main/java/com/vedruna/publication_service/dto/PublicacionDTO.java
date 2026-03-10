package com.vedruna.publication_service.dto;

import java.time.LocalDateTime;
import com.vedruna.publication_service.persistance.models.Privacidad;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PublicacionDTO {
    private Long id;
    private String userId;
    private String imageUrl;
    private String titulo;
    private String comentario;
    private Privacidad privacidad;
    private LocalDateTime createdAt;
}
