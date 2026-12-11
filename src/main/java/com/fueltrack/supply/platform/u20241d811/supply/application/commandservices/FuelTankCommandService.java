package com.fueltrack.supply.platform.u20241d811.supply.application.commandservices;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.SeedFuelTanksCommand;

/**
 * contract of the fuel tank command service
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public interface FuelTankCommandService {

    /**
     * populates the initial fuel tanks only when the table is empty
     *
     * @param command the seed fuel tanks command
     */
    void handle(SeedFuelTanksCommand command);
}
