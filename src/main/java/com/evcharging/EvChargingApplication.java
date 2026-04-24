package com.evcharging;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicación Spring Boot.
 * Backend del Sistema de Gestión de Estaciones de Carga para VE.
 * Implementa el Patrón State para gestionar los estados de la estación.
 *
 * Para ejecutar: mvn spring-boot:run
 * API disponible en: http://localhost:8080/api/station
 */
@SpringBootApplication
public class EvChargingApplication {

    public static void main(String[] args) {
        SpringApplication.run(EvChargingApplication.class, args);
    }
}
