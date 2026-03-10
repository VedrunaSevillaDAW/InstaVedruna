package com.vedruna.notification_service.services;

import java.util.List;

public interface NotificacionService {
    void enviarNotificacion(List<String> tokens, String titulo, String cuerpo);
}
