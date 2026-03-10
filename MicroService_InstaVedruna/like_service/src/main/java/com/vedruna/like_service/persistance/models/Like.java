package com.vedruna.like_service.persistance.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@Entity
@Table(name = "likes")
public class Like implements Serializable {
    @EmbeddedId
    private LikeId likeId;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Like(LikeId likeId) {
        this.likeId = likeId;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
