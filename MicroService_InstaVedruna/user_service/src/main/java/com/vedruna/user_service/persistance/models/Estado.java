package com.vedruna.user_service.persistance.models;

/**
 * Enumeración que define los posibles estados de una relación de seguimiento
 * entre usuarios.
 * 
 * - PENDIENTE: la solicitud de seguimiento ha sido enviada pero aún no ha sido
 * aceptada
 * - ACEPTADO: la solicitud de seguimiento fue aceptada por el usuario seguido
 * - RECHAZADO: la solicitud de seguimiento fue rechazada por el usuario seguido
 */
public enum Estado {
    PENDIENTE,
    ACEPTADO,
    RECHAZADO,
    BLOQUEADO
}
