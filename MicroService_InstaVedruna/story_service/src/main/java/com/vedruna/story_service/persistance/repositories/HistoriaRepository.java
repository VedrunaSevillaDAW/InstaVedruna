package com.vedruna.story_service.persistance.repositories;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vedruna.story_service.persistance.models.Historia;

@Repository
public interface HistoriaRepository extends JpaRepository<Historia, Long> {
    List<Historia> findByUserId(String userId);
}
