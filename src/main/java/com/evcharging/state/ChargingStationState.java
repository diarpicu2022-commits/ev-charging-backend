package com.evcharging.state;

import com.evcharging.model.ChargingStation;

/**
 * Interfaz del Patrón State para la estación de carga.
 * Define todas las acciones posibles que se pueden intentar
 * sin importar el estado actual de la estación.
 */
public interface ChargingStationState {

    /**
     * Conecta un vehículo a la estación.
     * Válido solo desde: AVAILABLE
     */
    void connect(ChargingStation station);

    /**
     * Inicia la sesión de carga activa.
     * Válido solo desde: CONNECTING
     */
    void startCharging(ChargingStation station);

    /**
     * Finaliza la sesión de carga cuando la batería está llena.
     * Válido solo desde: CHARGING
     */
    void completeCharge(ChargingStation station);

    /**
     * Desconecta el vehículo de la estación.
     * Válido desde: CONNECTING, COMPLETED
     */
    void disconnect(ChargingStation station);

    /**
     * Reporta un error de hardware o software.
     * Válido desde: AVAILABLE, CONNECTING, CHARGING
     */
    void reportError(ChargingStation station, String errorMessage);

    /**
     * Activa el modo de mantenimiento preventivo/correctivo.
     * Válido solo desde: AVAILABLE
     */
    void startMaintenance(ChargingStation station);

    /**
     * Finaliza el mantenimiento y deja la estación disponible.
     * Válido solo desde: MAINTENANCE
     */
    void endMaintenance(ChargingStation station);

    /**
     * Resetea el error y vuelve al estado disponible.
     * Válido solo desde: ERROR
     */
    void resetError(ChargingStation station);

    /**
     * Retorna el nombre del estado actual como String.
     */
    String getStateName();
}
