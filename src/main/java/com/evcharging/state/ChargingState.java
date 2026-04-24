package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Estado CHARGING: la estación está transfiriendo energía activamente
 * al vehículo eléctrico. El inversor DC está operando.
 * Transiciones permitidas: completeCharge(), reportError()
 */
public class ChargingState implements ChargingStationState {

    // ─── Atributos ────────────────────────────────────────────────────────────
    private static final String STATE_NAME = "CHARGING";

    // ─── Constructor ──────────────────────────────────────────────────────────
    public ChargingState() {}

    // ─── Métodos del Patrón State ─────────────────────────────────────────────

    @Override
    public void connect(ChargingStation station) {
        // Transición inválida: el puerto está en uso
        System.out.println("[CHARGING] Error: El puerto está ocupado con una carga activa.");
        station.addLogEntry("ERROR: Puerto ocupado. Carga en progreso.");
    }

    @Override
    public void startCharging(ChargingStation station) {
        // Transición inválida: ya está cargando
        System.out.println("[CHARGING] Error: La carga ya está en progreso.");
        station.addLogEntry("ERROR: Ya existe una sesión de carga activa.");
    }

    @Override
    public void completeCharge(ChargingStation station) {
        // Transición válida: CHARGING → COMPLETED
        System.out.println("[CHARGING] Carga completada. Deteniendo flujo de corriente...");
        station.addLogEntry("Batería cargada al 100%. Inversor DC detenido. Vehículo conectado.");
        station.setState(new CompletedState());
    }

    @Override
    public void disconnect(ChargingStation station) {
        // Caso especial: desconexión forzada durante carga (emergencia)
        // Por seguridad eléctrica, primero detenemos la corriente y luego liberamos
        System.out.println("[CHARGING] ADVERTENCIA: Desconexión durante carga. Deteniendo corriente por seguridad.");
        station.addLogEntry("ADVERTENCIA: Desconexión de emergencia. Flujo detenido. Estación disponible.");
        station.setState(new AvailableState());
    }

    @Override
    public void reportError(ChargingStation station, String errorMessage) {
        // Transición válida: CHARGING → ERROR (falla crítica durante carga)
        System.out.println("[CHARGING] ERROR CRÍTICO durante carga: " + errorMessage);
        station.addLogEntry("ERROR CRÍTICO: " + errorMessage + ". Carga abortada por seguridad.");
        station.setLastError(errorMessage);
        station.setState(new ErrorState());
    }

    @Override
    public void startMaintenance(ChargingStation station) {
        // Transición inválida: no se puede iniciar mantenimiento con carga activa
        System.out.println("[CHARGING] Error: No se puede activar mantenimiento durante carga activa.");
        station.addLogEntry("ERROR: Finalice o detenga la carga antes de mantenimiento.");
    }

    @Override
    public void endMaintenance(ChargingStation station) {
        // Transición inválida
        System.out.println("[CHARGING] Error: La estación no está en mantenimiento.");
        station.addLogEntry("ERROR: No hay mantenimiento activo.");
    }

    @Override
    public void resetError(ChargingStation station) {
        // Transición inválida
        System.out.println("[CHARGING] Error: No hay error activo para resetear.");
        station.addLogEntry("ERROR: No hay error activo.");
    }

    @Override
    public String getStateName() {
        return STATE_NAME;
    }
}
