package com.vedruna.story_service.dto;

import java.util.List;
import lombok.Data;

@Data
public class HistoriaRequestDTO {
    private String userId;
    private List<HistoriaImagenDTO> imagenes;
}
