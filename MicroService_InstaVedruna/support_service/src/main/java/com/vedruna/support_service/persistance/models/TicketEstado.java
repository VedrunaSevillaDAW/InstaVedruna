package com.vedruna.support_service.persistance.models;

/**
 * Enumerado que define los posibles estados de un ticket de soporte.
 * 
 * El ciclo de vida de un ticket es:
 * ABIERTO → EN_PROCESO → CERRADO
 * 
 * - ABIERTO: el ticket ha sido creado pero aún no se ha atendido
 * - EN_PROCESO: un agente de soporte está trabajando en el ticket
 * - CERRADO: el ticket ha sido resuelto y cerrado
 */
public enum TicketEstado {
    abierto,
    en_proceso,
    cerrado
}
