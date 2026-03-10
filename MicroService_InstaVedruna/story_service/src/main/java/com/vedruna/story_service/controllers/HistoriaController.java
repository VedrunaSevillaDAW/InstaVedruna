package com.vedruna.story_service.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vedruna.story_service.dto.HistoriaDTO;
import com.vedruna.story_service.dto.HistoriaRequestDTO;
import com.vedruna.story_service.services.HistoriaService;

@RestController
@RequestMapping("/api/historias")
public class HistoriaController {

    @Autowired
    private HistoriaService historiaService;

    @PostMapping
    public ResponseEntity<HistoriaDTO> createHistoria(@RequestBody HistoriaRequestDTO requestDTO) {
        HistoriaDTO historiaDTO = historiaService.createHistoria(requestDTO);
        return new ResponseEntity<>(historiaDTO, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<HistoriaDTO>> getAllHistorias() {
        List<HistoriaDTO> historias = historiaService.getAllHistorias();
        return new ResponseEntity<>(historias, HttpStatus.OK);
    }

    @GetMapping("/{historiaId}")
    public ResponseEntity<HistoriaDTO> getHistoriaById(@PathVariable Long historiaId) {
        HistoriaDTO historiaDTO = historiaService.getHistoriaById(historiaId);
        return new ResponseEntity<>(historiaDTO, HttpStatus.OK);
    }

    @DeleteMapping("/{historiaId}")
    public ResponseEntity<Void> deleteHistoria(@PathVariable Long historiaId, @RequestParam String userId) {
        historiaService.deleteHistoria(historiaId, userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
