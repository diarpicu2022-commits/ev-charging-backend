package com.evcharging.model;

import com.evcharging.state.AvailableState;
import com.evcharging.state.ChargingStationState;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * CONTEXTO del Patrón State.
 * Representa una estación de carga para vehículos eléctricos.
 * Delega todo el comportamiento al estado concreto actual.
 * Bean singleton de Spring para simular una estación real.
 */
@Component
public class ChargingStation {

    // ─── Atributos ────────────────────────────────────────────────────────────

    /** Estado actual de la estación (Patrón State) */
    private ChargingStationState currentState;

    /** Identificador único de la estación */
    private final String stationId;

    /** Potencia máxima de carga en kW */
    private final double maxPowerKw;

    /** Tipo de conector soportado */
    private final String connectorType;

    /** Último error registrado */
    private String lastError;

    /** Historial de eventos de la sesión */
    private final List<String> eventLog;

    private static final DateTimeFormatter TIME_FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    // ─── Constructor ──────────────────────────────────────────────────────────

    public ChargingStation() {
        // La estación arranca siempre en estado AVAILABLE
        this.currentState = new AvailableState();
        this.stationId = "EV-STATION-001";
        this.maxPowerKw = 150.0; // Cargador DC rápido de 150kW
        this.connectorType = "CCS2 / CHAdeMO";
        this.lastError = null;
        this.eventLog = new ArrayList<>();
        addLogEntry("Estación inicializada. Estado: AVAILABLE.");
    }

    // ─── Métodos del Contexto (delegación al State) ───────────────────────────

    /**
     * Delega la acción de conectar al estado actual.
     */
    public void connect() {
        currentState.connect(this);
    }

    /**
     * Delega la acción de iniciar carga al estado actual.
     */
    public void startCharging() {
        currentState.startCharging(this);
    }

    /**
     * Delega la acción de completar carga al estado actual.
     */
    public void completeCharge() {
        currentState.completeCharge(this);
    }

    /**
     * Delega la acción de desconectar al estado actual.
     */
    public void disconnect() {
        currentState.disconnect(this);
    }

    /**
     * Delega el reporte de error al estado actual.
     */
    public void reportError(String errorMessage) {
        currentState.reportError(this, errorMessage);
    }

    /**
     * Delega la activación de mantenimiento al estado actual.
     */
    public void startMaintenance() {
        currentState.startMaintenance(this);
    }

    /**
     * Delega la finalización de mantenimiento al estado actual.
     */
    public void endMaintenance() {
        currentState.endMaintenance(this);
    }

    /**
     * Delega el reset de error al estado actual.
     */
    public void resetError() {
        currentState.resetError(this);
    }

    // ─── Métodos auxiliares ───────────────────────────────────────────────────

    /**
     * Agrega una entrada con timestamp al log de eventos.
     */
    public void addLogEntry(String message) {
        String timestamp = LocalDateTime.now().format(TIME_FORMATTER);
        eventLog.add("[" + timestamp + "] " + message);
        // Mantener máximo 50 entradas en el log
        if (eventLog.size() > 50) {
            eventLog.remove(0);
        }
    }

    // ─── Getters y Setters ────────────────────────────────────────────────────

    public void setState(ChargingStationState newState) {
        System.out.println("Transición: " + currentState.getStateName()
                + " → " + newState.getStateName());
        this.currentState = newState;
    }

    public ChargingStationState getCurrentState() {
        return currentState;
    }

    public String getStateName() {
        return currentState.getStateName();
    }

    public String getStationId() {
        return stationId;
    }

    public double getMaxPowerKw() {
        return maxPowerKw;
    }

    public String getConnectorType() {
        return connectorType;
    }

    public String getLastError() {
        return lastError;
    }

    public void setLastError(String lastError) {
        this.lastError = lastError;
    }

    public List<String> getEventLog() {
        return new ArrayList<>(eventLog);
    }
}
