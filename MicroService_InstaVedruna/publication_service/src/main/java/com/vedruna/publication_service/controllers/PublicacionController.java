package com.vedruna.publication_service.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vedruna.publication_service.dto.PublicacionDTO;
import com.vedruna.publication_service.services.PublicacionService;

@RestController
@RequestMapping("/api/publicaciones")
public class PublicacionController {

    @Autowired
    private PublicacionService publicacionService;

    @PostMapping
    public ResponseEntity<PublicacionDTO> crearPublicacion(@RequestBody PublicacionDTO publicacionDTO) {
        PublicacionDTO created = publicacionService.crearPublicacion(publicacionDTO);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublicacionDTO> obtenerPublicacionPorId(@PathVariable Long id) {
        PublicacionDTO publicacionDTO = publicacionService.obtenerPublicacionPorId(id);
        return new ResponseEntity<>(publicacionDTO, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<PublicacionDTO>> obtenerPublicacionesPorUsuario(@PathVariable String userId) {
        List<PublicacionDTO> posts = publicacionService.obtenerPublicacionesPorUsuario(userId);
        return ResponseEntity.ok(posts);
    }

    @PostMapping("/batch")
    public ResponseEntity<List<PublicacionDTO>> obtenerPublicacionesPorIds(@RequestBody List<Long> ids) {
        List<PublicacionDTO> posts = publicacionService.obtenerPublicacionesPorIds(ids);
        return ResponseEntity.ok(posts);
    }

    @GetMapping("/all/{userId}")
    public ResponseEntity<List<PublicacionDTO>> obtenerTodasLasPublicaciones(@PathVariable String userId) {
        List<PublicacionDTO> publicaciones = publicacionService.obtenerTodasLasPublicaciones(userId);
        return new ResponseEntity<>(publicaciones, HttpStatus.OK);
    }
}
