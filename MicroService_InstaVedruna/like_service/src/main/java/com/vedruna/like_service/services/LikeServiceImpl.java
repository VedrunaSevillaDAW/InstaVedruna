package com.vedruna.like_service.services;

import com.vedruna.like_service.clients.PublicationClient;
import com.vedruna.like_service.dto.PublicacionDTO;
import com.vedruna.like_service.dto.LikeDTO;
import com.vedruna.like_service.persistance.models.Like;
import com.vedruna.like_service.persistance.models.LikeId;
import com.vedruna.like_service.persistance.repositories.LikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private LikeRepository likeRepository;

    @Autowired
    private PublicationClient publicationClient;

    @Override
    @Transactional
    public LikeDTO darLike(LikeDTO likeDTO) {
        LikeId id = new LikeId(likeDTO.getUserId(), likeDTO.getPublicacionId());
        if (!likeRepository.existsById(id)) {
            Like like = new Like(id);
            likeRepository.save(like);
        }
        return new LikeDTO(likeDTO.getUserId(), likeDTO.getPublicacionId());
    }

    @Override
    @Transactional
    public void quitarLike(String userId, Long publicacionId) {
        LikeId id = new LikeId(userId, publicacionId);
        likeRepository.deleteById(id);
    }

    @Override
    public List<LikeDTO> obtenerLikesPorPublicacion(Long publicacionId) {
        return likeRepository.findByLikeIdPublicacionId(publicacionId).stream()
                .map(l -> new LikeDTO(l.getLikeId().getUserId(), l.getLikeId().getPublicacionId()))
                .collect(Collectors.toList());
    }

    @Override
    public List<LikeDTO> obtenerLikesPorUsuario(String userId) {
        List<Like> likes = likeRepository.findByLikeIdUserId(userId);
        List<Long> postIds = likes.stream()
                .map(l -> l.getLikeId().getPublicacionId())
                .collect(Collectors.toList());

        if (postIds.isEmpty()) return List.of();
 
        List<PublicacionDTO> postsDetails = publicationClient.obtenerPublicacionesPorIds(postIds);
        
        return likes.stream().map(l -> {
            LikeDTO dto = new LikeDTO(l.getLikeId().getUserId(), l.getLikeId().getPublicacionId());
            postsDetails.stream()
                    .filter(p -> p.getId().equals(l.getLikeId().getPublicacionId()))
                    .findFirst()
                    .ifPresent(p -> dto.setImageUrl(p.getImageUrl()));
            return dto;
        }).toList();
    }

    @Override
    public long contarLikesPorPublicacion(Long publicacionId) {
        return likeRepository.countByLikeIdPublicacionId(publicacionId);
    }

    @Override
    public boolean haDadoLike(String userId, Long publicacionId) {
        return likeRepository.existsById(new LikeId(userId, publicacionId));
    }
}
