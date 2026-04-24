package com.evcharging.dto;

import java.util.List;

/**
 * DTO que transfiere el estado completo de la estación al frontend.
 * Inmutable: se construye con el constructor y no tiene setters.
 */
public class StationStatusDto {

    // ─── Atributos ────────────────────────────────────────────────────────────

    private final String stationId;
    private final String currentState;
    private final String connectorType;
    private final double maxPowerKw;
    private final String lastError;
    private final List<String> eventLog;
    private final List<String> availableActions;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public StationStatusDto(
            String stationId,
            String currentState,
            String connectorType,
            double maxPowerKw,
            String lastError,
            List<String> eventLog,
            List<String> availableActions
    ) {
        this.stationId = stationId;
        this.currentState = currentState;
        this.connectorType = connectorType;
        this.maxPowerKw = maxPowerKw;
        this.lastError = lastError;
        this.eventLog = eventLog;
        this.availableActions = availableActions;
    }

    // ─── Getters ──────────────────────────────────────────────────────────────

    public String getStationId() { return stationId; }
    public String getCurrentState() { return currentState; }
    public String getConnectorType() { return connectorType; }
    public double getMaxPowerKw() { return maxPowerKw; }
    public String getLastError() { return lastError; }
    public List<String> getEventLog() { return eventLog; }
    public List<String> getAvailableActions() { return availableActions; }
}
