package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado CONNECTING: el vehículo está físicamente conectado pero
 * el protocolo de comunicación (OCPP/CCS/CHAdeMO) aún no ha establecido
 * los parámetros de carga.
 * Transiciones permitidas: startCharging(), disconnect(), reportError()
 */
public class ConnectingState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "CONNECTING";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public ConnectingState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición inválida: ya hay un vehículo conectado
        System.out.println("[CONNECTING] Error: Ya hay un vehículo en proceso de conexión.");
        station.addLogEntry("ERROR: Puerto ocupado, otro vehículo conectándose.");
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición válida: CONNECTING → CHARGING
        System.out.println("[CONNECTING] Handshake completado. Iniciando flujo de corriente...");
        station.addLogEntry("Protocolo OCPP negociado. Corriente de carga iniciada.");
        station.setState(new ChargingState());
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición inválida: la carga no ha comenzado aún
        System.out.println("[CONNECTING] Error: La carga aún no ha iniciado.");
        station.addLogEntry("ERROR: No hay carga activa para completar.");
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Transición válida: CONNECTING → AVAILABLE (cancelación de conexión)
        System.out.println("[CONNECTING] Vehículo desconectado durante handshake.");
        station.addLogEntry("Conexión cancelada por el usuario. Estación disponible.");
        station.setState(new AvailableState());
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Transición válida: CONNECTING → ERROR
        System.out.println("[CONNECTING] Error durante el handshake: " + errorMessage);
        station.addLogEntry("FALLA EN HANDSHAKE: " + errorMessage);
        station.setLastError(errorMessage);
        station.setState(new ErrorState());
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición inválida: hay un vehículo conectado
        System.out.println("[CONNECTING] Error: No se puede iniciar mantenimiento con vehículo conectado.");
        station.addLogEntry("ERROR: Desconectar vehículo antes de activar mantenimiento.");
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición inválida
        System.out.println("[CONNECTING] Error: La estación no está en mantenimiento.");
        station.addLogEntry("ERROR: No hay mantenimiento activo.");
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición inválida
        System.out.println("[CONNECTING] Error: No hay error activo para resetear.");
        station.addLogEntry("ERROR: No hay error activo.");
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
