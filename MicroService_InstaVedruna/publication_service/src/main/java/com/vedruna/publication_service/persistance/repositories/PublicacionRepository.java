package com.vedruna.publication_service.persistance.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vedruna.publication_service.persistance.models.Publicacion;
import com.vedruna.publication_service.persistance.models.Privacidad;

@Repository
public interface PublicacionRepository extends JpaRepository<Publicacion, Long> {
    List<Publicacion> findByUserId(String userId);
    List<Publicacion> findByPrivacidad(Privacidad privacidad);
}
