package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado COMPLETED: la sesión de carga finalizó exitosamente.
 * El vehículo sigue físicamente conectado al conector.
 * El usuario debe desconectarlo para liberar la estación.
 * Transiciones permitidas: disconnect()
 */
public class CompletedState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "COMPLETED";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public CompletedState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición inválida: el conector está ocupado por el vehículo completado
        System.out.println("[COMPLETED] Error: El conector sigue ocupado. Desconecte el vehículo primero.");
        station.addLogEntry("ERROR: Desconecte el vehículo actual para conectar uno nuevo.");
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición inválida: la batería ya está cargada
        System.out.println("[COMPLETED] Error: La carga ya fue completada al 100%.");
        station.addLogEntry("ERROR: La batería del vehículo ya está completamente cargada.");
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición inválida: ya está completada
        System.out.println("[COMPLETED] Error: La carga ya fue completada previamente.");
        station.addLogEntry("ERROR: Sesión de carga ya está en estado COMPLETADA.");
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Transición válida: COMPLETED → AVAILABLE
        System.out.println("[COMPLETED] Vehículo desconectado. Estación liberada y disponible.");
        station.addLogEntry("Vehículo desconectado. Puerto liberado. Estación disponible para próxima carga.");
        station.setState(new AvailableState());
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Carga ya completada, error post-carga (ej: falla en el conector al retirar)
        System.out.println("[COMPLETED] Error post-carga: " + errorMessage);
        station.addLogEntry("ERROR POST-CARGA: " + errorMessage);
        station.setLastError(errorMessage);
        station.setState(new ErrorState());
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición inválida: vehículo aún conectado
        System.out.println("[COMPLETED] Error: Desconecte el vehículo antes de iniciar mantenimiento.");
        station.addLogEntry("ERROR: No se puede iniciar mantenimiento con vehículo conectado.");
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición inválida
        System.out.println("[COMPLETED] Error: La estación no está en mantenimiento.");
        station.addLogEntry("ERROR: No hay mantenimiento activo.");
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición inválida
        System.out.println("[COMPLETED] Error: No hay error activo para resetear.");
        station.addLogEntry("ERROR: No hay error activo.");
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
