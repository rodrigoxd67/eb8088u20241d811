package com.fueltrack.supply.platform.u20241d811.supply.application.internal.eventhandlers;

import com.fueltrack.supply.platform.u20241d811.supply.application.commandservices.FuelTankCommandService;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.SeedFuelTanksCommand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * handler that seeds the fuel tanks when the application is ready
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Service
public class ApplicationReadyEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    private final FuelTankCommandService fuelTankCommandService;

    /**
     * creates the handler with the fuel tank command service
     *
     * @param fuelTankCommandService the fuel tank command service
     */
    public ApplicationReadyEventHandler(FuelTankCommandService fuelTankCommandService) {
        this.fuelTankCommandService = fuelTankCommandService;
    }

    /**
     * seeds the fuel tanks only if the table is empty
     *
     * @param event the application ready event
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to verify if fuel tanks seeding is needed for {} at {}", applicationName, currentTimestamp());
        fuelTankCommandService.handle(new SeedFuelTanksCommand());
        LOGGER.info("Fuel tanks seeding verification finished for {} at {}", applicationName, currentTimestamp());
    }

    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
