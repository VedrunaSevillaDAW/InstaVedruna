package com.vedruna.like_service.persistance.repositories;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vedruna.like_service.persistance.models.Like;
import com.vedruna.like_service.persistance.models.LikeId;

@Repository
public interface LikeRepository extends JpaRepository<Like, LikeId> {
    List<Like> findByLikeIdPublicacionId(Long publicacionId);
    List<Like> findByLikeIdUserId(String userId);
    Optional<Like> findByLikeIdUserIdAndLikeIdPublicacionId(String userId, Long publicacionId);
    long countByLikeIdPublicacionId(Long publicacionId);
    void deleteByLikeIdUserIdAndLikeIdPublicacionId(String userId, Long publicacionId);
}
