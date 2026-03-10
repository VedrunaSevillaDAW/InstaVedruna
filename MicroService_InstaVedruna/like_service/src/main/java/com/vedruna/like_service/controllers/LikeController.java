package com.vedruna.like_service.controllers;

import com.vedruna.like_service.dto.LikeDTO;
import com.vedruna.like_service.services.LikeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping({"/api/likes", "/api/publicaciones/likes"})
@Tag(name = "Likes", description = "API para la gestión de likes en publicaciones")
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Operation(summary = "Dar like a una publicación")
    @PostMapping
    public ResponseEntity<LikeDTO> darLike(@RequestBody LikeDTO likeDTO) {
        LikeDTO nuevoLike = likeService.darLike(likeDTO);
        return new ResponseEntity<>(nuevoLike, HttpStatus.CREATED);
    }

    @Operation(summary = "Quitar like de una publicación")
    @DeleteMapping("/{userId}/{publicacionId}")
    public ResponseEntity<String> quitarLike(@PathVariable String userId, @PathVariable Long publicacionId) {
        likeService.quitarLike(userId, publicacionId);
        return ResponseEntity.ok("Like eliminado con éxito");
    }

    @Operation(summary = "Obtener likes de una publicación")
    @GetMapping("/publicacion/{publicacionId}")
    public ResponseEntity<List<LikeDTO>> obtenerLikesPorPublicacion(@PathVariable Long publicacionId) {
        return ResponseEntity.ok(likeService.obtenerLikesPorPublicacion(publicacionId));
    }

    @Operation(summary = "Obtener publicaciones que le gustan a un usuario")
    @GetMapping("/{userId}")
    public ResponseEntity<List<LikeDTO>> obtenerLikesPorUsuario(@PathVariable String userId) {
        return ResponseEntity.ok(likeService.obtenerLikesPorUsuario(userId));
    }

    @Operation(summary = "Contar likes de una publicación")
    @GetMapping("/count/{publicacionId}")
    public ResponseEntity<Long> contarLikes(@PathVariable Long publicacionId) {
        return ResponseEntity.ok(likeService.contarLikesPorPublicacion(publicacionId));
    }

    @Operation(summary = "Verificar si un usuario dio like")
    @GetMapping("/check/{userId}/{publicacionId}")
    public ResponseEntity<Boolean> haDadoLike(@PathVariable String userId, @PathVariable Long publicacionId) {
        return ResponseEntity.ok(likeService.haDadoLike(userId, publicacionId));
    }
}
