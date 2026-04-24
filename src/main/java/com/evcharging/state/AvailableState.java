package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado AVAILABLE: la estación está libre y operativa.
 * Transiciones permitidas: connect(), startMaintenance(), reportError()
 */
public class AvailableState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "AVAILABLE";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public AvailableState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición válida: AVAILABLE → CONNECTING
        System.out.println("[AVAILABLE] Vehículo detectado. Iniciando conexión...");
        station.addLogEntry("Vehículo conectado. Iniciando protocolo de handshake.");
        station.setState(new ConnectingState());
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición inválida: no hay vehículo conectado
        System.out.println("[AVAILABLE] Error: No hay vehículo conectado para iniciar carga.");
        station.addLogEntry("ERROR: Intento de carga sin vehículo conectado.");
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición inválida
        System.out.println("[AVAILABLE] Error: No hay carga activa para completar.");
        station.addLogEntry("ERROR: No hay sesión de carga activa.");
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Transición inválida: no hay nada conectado
        System.out.println("[AVAILABLE] Error: No hay vehículo conectado para desconectar.");
        station.addLogEntry("ERROR: Intento de desconexión sin vehículo.");
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Transición válida: AVAILABLE → ERROR
        System.out.println("[AVAILABLE] Error de hardware reportado: " + errorMessage);
        station.addLogEntry("FALLA DETECTADA: " + errorMessage);
        station.setLastError(errorMessage);
        station.setState(new ErrorState());
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición válida: AVAILABLE → MAINTENANCE
        System.out.println("[AVAILABLE] Activando modo mantenimiento...");
        station.addLogEntry("Modo mantenimiento activado por operario.");
        station.setState(new MaintenanceState());
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición inválida: no estamos en mantenimiento
        System.out.println("[AVAILABLE] Error: La estación no está en mantenimiento.");
        station.addLogEntry("ERROR: No hay mantenimiento activo para finalizar.");
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición inválida: no hay error activo
        System.out.println("[AVAILABLE] Error: No hay error activo para resetear.");
        station.addLogEntry("ERROR: No hay error activo.");
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
