package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado ERROR: la estación ha detectado una falla de hardware o software
 * y está bloqueada hasta que un técnico la resetee manualmente.
 * Transiciones permitidas: resetError()
 */
public class ErrorState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "ERROR";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public ErrorState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición inválida: el sistema está en falla
        System.out.println("[ERROR] Sistema en falla. Reset requerido antes de usar la estación.");
        station.addLogEntry("ERROR: Operación bloqueada. Resetear el error primero.");
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición inválida
        System.out.println("[ERROR] Sistema en falla. No se puede iniciar carga.");
        station.addLogEntry("ERROR: Carga bloqueada. Sistema en estado de error.");
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición inválida
        System.out.println("[ERROR] Sistema en falla. No hay carga activa.");
        station.addLogEntry("ERROR: No hay sesión de carga activa.");
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Caso permitido: desconectar el vehículo por seguridad aunque haya error
        System.out.println("[ERROR] Desconexión de emergencia permitida en estado de error.");
        station.addLogEntry("Desconexión de emergencia ejecutada. Resetear error para continuar.");
        // No cambia de estado: sigue en ERROR, pero registra la acción
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Actualizar el mensaje de error (puede haber múltiples fallas)
        System.out.println("[ERROR] Error adicional reportado: " + errorMessage);
        station.addLogEntry("ERROR ADICIONAL: " + errorMessage);
        station.setLastError(errorMessage);
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición inválida: resolver el error primero
        System.out.println("[ERROR] Resetear el error antes de iniciar mantenimiento.");
        station.addLogEntry("ERROR: Resetear el sistema antes de iniciar mantenimiento.");
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición inválida
        System.out.println("[ERROR] La estación no está en mantenimiento.");
        station.addLogEntry("ERROR: No hay mantenimiento activo.");
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición válida: ERROR → AVAILABLE
        System.out.println("[ERROR] Error reseteado manualmente. Sistema reiniciando...");
        station.addLogEntry("Error reseteado por operario. Diagnóstico completado. Estación disponible.");
        station.setLastError(null);
        station.setState(new AvailableState());
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
