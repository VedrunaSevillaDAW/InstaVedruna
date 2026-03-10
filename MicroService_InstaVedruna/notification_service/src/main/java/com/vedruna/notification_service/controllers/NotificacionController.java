package com.vedruna.notification_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vedruna.notification_service.dto.NotificacionRequest;
import com.vedruna.notification_service.services.NotificacionService;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionService notificacionService;

    @PostMapping("/enviar")
    public ResponseEntity<String> enviarNotificacion(@RequestBody NotificacionRequest request) {
        notificacionService.enviarNotificacion(request.getTokens(), request.getTitulo(), request.getCuerpo());
        return ResponseEntity.ok("Notificaciones enviadas");
    }
}
