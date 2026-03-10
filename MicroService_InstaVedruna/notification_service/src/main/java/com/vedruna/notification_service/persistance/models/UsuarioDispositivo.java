package com.vedruna.notification_service.persistance.models;

import java.io.Serializable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Table(name = "usuario_dispositivo")
public class UsuarioDispositivo implements Serializable {
    @EmbeddedId
    private UsuarioDispositivoId id;
}
