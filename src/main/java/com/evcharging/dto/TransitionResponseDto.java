package com.evcharging.dto;

/**
 * DTO de respuesta para las peticiones de transición de estado.
 * Informa al frontend si la transición fue válida o no.
 */
public class TransitionResponseDto {

    // ─── Atributos ────────────────────────────────────────────────────────────

    private final boolean success;
    private final String previousState;
    private final String currentState;
    private final String message;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public TransitionResponseDto(
            boolean success,
            String previousState,
            String currentState,
            String message
    ) {
        this.success = success;
        this.previousState = previousState;
        this.currentState = currentState;
        this.message = message;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public boolean isSuccess() { return success; }
    public String getPreviousState() { return previousState; }
    public String getCurrentState() { return currentState; }
    public String getMessage() { return message; }
}
