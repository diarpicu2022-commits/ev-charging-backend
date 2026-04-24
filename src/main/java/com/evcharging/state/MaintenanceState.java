package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado MAINTENANCE: la estación está fuera de servicio para
 * mantenimiento preventivo o correctivo por el operario técnico.
 * Transiciones permitidas: endMaintenance()
 */
public class MaintenanceState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "MAINTENANCE";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public MaintenanceState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición inválida: estación fuera de servicio
        System.out.println("[MAINTENANCE] Error: Estación fuera de servicio por mantenimiento.");
        station.addLogEntry("ERROR: No se puede conectar. Estación en modo mantenimiento.");
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición inválida
        System.out.println("[MAINTENANCE] Error: No se puede cargar durante mantenimiento.");
        station.addLogEntry("ERROR: Operación de carga bloqueada durante mantenimiento.");
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición inválida
        System.out.println("[MAINTENANCE] Error: No hay carga activa durante mantenimiento.");
        station.addLogEntry("ERROR: No hay sesión de carga activa.");
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Transición inválida: no hay vehículo conectado
        System.out.println("[MAINTENANCE] Error: No hay vehículo conectado durante mantenimiento.");
        station.addLogEntry("ERROR: No hay vehículo conectado para desconectar.");
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Caso especial: error descubierto durante el mismo mantenimiento
        System.out.println("[MAINTENANCE] Error descubierto durante mantenimiento: " + errorMessage);
        station.addLogEntry("FALLA DETECTADA EN MANTENIMIENTO: " + errorMessage);
        station.setLastError(errorMessage);
        station.setState(new ErrorState());
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición inválida: ya está en mantenimiento
        System.out.println("[MAINTENANCE] Error: La estación ya está en modo mantenimiento.");
        station.addLogEntry("ERROR: Ya está activo el modo de mantenimiento.");
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición válida: MAINTENANCE → AVAILABLE
        System.out.println("[MAINTENANCE] Mantenimiento finalizado. Estación habilitada.");
        station.addLogEntry("Mantenimiento completado. Diagnóstico OK. Estación disponible.");
        station.setState(new AvailableState());
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición inválida
        System.out.println("[MAINTENANCE] Error: No hay error activo para resetear.");
        station.addLogEntry("ERROR: No hay error activo.");
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
