package com.evcharging.controller;

import com.evcharging.dto.StationStatusDto;
import com.evcharging.dto.TransitionResponseDto;
import com.evcharging.model.ChargingStation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller para la estación de carga.
 * Expone los endpoints que el frontend consume para controlar
 * la máquina de estados de la estación.
 */
@RestController
@RequestMapping("/api/station")
@CrossOrigin(origins = "*") // Permite conexiones del frontend en desarrollo
public class ChargingStationController {

    // ─── Atributos ────────────────────────────────────────────────────────────

    /** La estación inyectada como singleton de Spring */
    private final ChargingStation chargingStation;

    // ─── Constructor ──────────────────────────────────────────────────────────

    public ChargingStationController(ChargingStation chargingStation) {
        this.chargingStation = chargingStation;
    }

    // ─── Endpoints ────────────────────────────────────────────────────────────

    /**
     * GET /api/station/status
     * Retorna el estado completo actual de la estación.
     */
    @GetMapping("/status")
    public ResponseEntity<StationStatusDto> getStatus() {
        StationStatusDto status = buildStatusDto();
        return ResponseEntity.ok(status);
    }

    /**
     * POST /api/station/connect
     * Conecta un vehículo: AVAILABLE → CONNECTING
     */
    @PostMapping("/connect")
    public ResponseEntity<TransitionResponseDto> connect() {
        String previousState = chargingStation.getStateName();
        chargingStation.connect();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/start-charging
     * Inicia la carga: CONNECTING → CHARGING
     */
    @PostMapping("/start-charging")
    public ResponseEntity<TransitionResponseDto> startCharging() {
        String previousState = chargingStation.getStateName();
        chargingStation.startCharging();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/complete-charge
     * Completa la carga: CHARGING → COMPLETED
     */
    @PostMapping("/complete-charge")
    public ResponseEntity<TransitionResponseDto> completeCharge() {
        String previousState = chargingStation.getStateName();
        chargingStation.completeCharge();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/disconnect
     * Desconecta el vehículo: CONNECTING/COMPLETED → AVAILABLE
     */
    @PostMapping("/disconnect")
    public ResponseEntity<TransitionResponseDto> disconnect() {
        String previousState = chargingStation.getStateName();
        chargingStation.disconnect();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/report-error
     * Reporta un error: ANY → ERROR
     * Body: { "message": "descripción del error" }
     */
    @PostMapping("/report-error")
    public ResponseEntity<TransitionResponseDto> reportError(
            @RequestBody Map<String, String> body) {
        String previousState = chargingStation.getStateName();
        String errorMessage = body.getOrDefault("message", "Error desconocido");
        chargingStation.reportError(errorMessage);
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/start-maintenance
     * Activa mantenimiento: AVAILABLE → MAINTENANCE
     */
    @PostMapping("/start-maintenance")
    public ResponseEntity<TransitionResponseDto> startMaintenance() {
        String previousState = chargingStation.getStateName();
        chargingStation.startMaintenance();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/end-maintenance
     * Finaliza mantenimiento: MAINTENANCE → AVAILABLE
     */
    @PostMapping("/end-maintenance")
    public ResponseEntity<TransitionResponseDto> endMaintenance() {
        String previousState = chargingStation.getStateName();
        chargingStation.endMaintenance();
        return buildTransitionResponse(previousState);
    }

    /**
     * POST /api/station/reset-error
     * Resetea el error: ERROR → AVAILABLE
     */
    @PostMapping("/reset-error")
    public ResponseEntity<TransitionResponseDto> resetError() {
        String previousState = chargingStation.getStateName();
        chargingStation.resetError();
        return buildTransitionResponse(previousState);
    }

    // ─── Métodos auxiliares ───────────────────────────────────────────────────

    /**
     * Construye el DTO de estado completo de la estación.
     */
    private StationStatusDto buildStatusDto() {
        List<String> availableActions = resolveAvailableActions();
        return new StationStatusDto(
                chargingStation.getStationId(),
                chargingStation.getStateName(),
                chargingStation.getConnectorType(),
                chargingStation.getMaxPowerKw(),
                chargingStation.getLastError(),
                chargingStation.getEventLog(),
                availableActions
        );
    }

    /**
     * Construye la respuesta de transición comparando estado antes/después.
     */
    private ResponseEntity<TransitionResponseDto> buildTransitionResponse(String previousState) {
        String currentState = chargingStation.getStateName();
        boolean success = !currentState.equals(previousState);
        String message = success
                ? "Transición exitosa: " + previousState + " → " + currentState
                : "Transición inválida desde estado " + previousState;
        TransitionResponseDto response = new TransitionResponseDto(
                success, previousState, currentState, message);
        return ResponseEntity.ok(response);
    }

    /**
     * Retorna las acciones disponibles según el estado actual.
     * Útil para que el frontend habilite/deshabilite botones dinámicamente.
     */
    private List<String> resolveAvailableActions() {
        return switch (chargingStation.getStateName()) {
            case "AVAILABLE"    -> List.of("connect", "startMaintenance", "reportError");
            case "CONNECTING"   -> List.of("startCharging", "disconnect", "reportError");
            case "CHARGING"     -> List.of("completeCharge", "disconnect", "reportError");
            case "COMPLETED"    -> List.of("disconnect");
            case "MAINTENANCE"  -> List.of("endMaintenance", "reportError");
            case "ERROR"        -> List.of("resetError");
            default             -> List.of();
        };
    }
}
