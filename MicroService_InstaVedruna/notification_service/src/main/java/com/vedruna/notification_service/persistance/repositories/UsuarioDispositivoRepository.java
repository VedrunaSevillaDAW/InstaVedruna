package com.vedruna.notification_service.persistance.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.vedruna.notification_service.persistance.models.UsuarioDispositivo;
import com.vedruna.notification_service.persistance.models.UsuarioDispositivoId;
import java.util.List;

@Repository
public interface UsuarioDispositivoRepository extends JpaRepository<UsuarioDispositivo, UsuarioDispositivoId> {
    List<UsuarioDispositivo> findByIdUserId(String userId);
}
