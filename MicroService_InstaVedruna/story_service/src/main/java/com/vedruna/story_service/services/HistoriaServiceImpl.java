package com.vedruna.story_service.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.vedruna.story_service.dto.HistoriaDTO;
import com.vedruna.story_service.dto.HistoriaRequestDTO;
import com.vedruna.story_service.mappers.HistoriaMapper;
import com.vedruna.story_service.persistance.models.Historia;
import com.vedruna.story_service.persistance.models.HistoriaImagen;
import com.vedruna.story_service.persistance.repositories.HistoriaRepository;

@Service
public class HistoriaServiceImpl implements HistoriaService {

    @Autowired
    private HistoriaRepository historiaRepository;

    @Autowired
    private HistoriaMapper historiaMapper;

    @Transactional
    @Override
    public HistoriaDTO createHistoria(HistoriaRequestDTO requestDTO) {
        Historia historia = new Historia();
        historia.setUserId(requestDTO.getUserId());
        historia.setCreatedAt(LocalDateTime.now());

        if (requestDTO.getImagenes() != null) {
            List<HistoriaImagen> imagenes = requestDTO.getImagenes().stream()
                .map(imgDTO -> {
                    HistoriaImagen img = new HistoriaImagen();
                    img.setImageUrl(imgDTO.getImageUrl());
                    img.setHistoria(historia);
                    return img;
                }).collect(Collectors.toList());
            historia.setImagenes(imagenes);
        }

        Historia savedHistoria = historiaRepository.save(historia);
        return historiaMapper.toDTO(savedHistoria);
    }

    @Transactional(readOnly = true)
    @Override
    public List<HistoriaDTO> getAllHistorias() {
        List<Historia> historias = historiaRepository.findAll();
        return historias.stream()
                .map(historiaMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    @Override
    public HistoriaDTO getHistoriaById(Long historiaId) {
        Historia historia = historiaRepository.findById(historiaId)
                .orElseThrow(() -> new RuntimeException("Historia no encontrada"));
        return historiaMapper.toDTO(historia);
    }

    @Transactional
    @Override
    public void deleteHistoria(Long historiaId, String userId) {
        Historia historia = historiaRepository.findById(historiaId)
                .orElseThrow(() -> new RuntimeException("Historia no encontrada"));
        if (!historia.getUserId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para eliminar esta historia");
        }
        historiaRepository.delete(historia);
    }
}
