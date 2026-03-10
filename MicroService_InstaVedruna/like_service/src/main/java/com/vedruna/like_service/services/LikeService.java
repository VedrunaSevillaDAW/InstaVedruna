package com.vedruna.like_service.services;

import com.vedruna.like_service.dto.LikeDTO;
import java.util.List;

public interface LikeService {
    LikeDTO darLike(LikeDTO likeDTO);
    void quitarLike(String userId, Long publicacionId);
    List<LikeDTO> obtenerLikesPorPublicacion(Long publicacionId);
    List<LikeDTO> obtenerLikesPorUsuario(String userId);
    long contarLikesPorPublicacion(Long publicacionId);
    boolean haDadoLike(String userId, Long publicacionId);
}
