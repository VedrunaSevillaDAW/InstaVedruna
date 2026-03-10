package com.vedruna.story_service.services;

import java.util.List;
import com.vedruna.story_service.dto.HistoriaDTO;
import com.vedruna.story_service.dto.HistoriaRequestDTO;

public interface HistoriaService {
    HistoriaDTO createHistoria(HistoriaRequestDTO requestDTO);
    List<HistoriaDTO> getAllHistorias();
    HistoriaDTO getHistoriaById(Long historiaId);
    void deleteHistoria(Long historiaId, String userId);
}
