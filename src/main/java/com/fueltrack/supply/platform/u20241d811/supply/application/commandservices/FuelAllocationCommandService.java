package com.fueltrack.supply.platform.u20241d811.supply.application.commandservices;

import com.fueltrack.supply.platform.u20241d811.shared.application.result.ApplicationError;
import com.fueltrack.supply.platform.u20241d811.shared.application.result.Result;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.CreateFuelAllocationCommand;

/**
 * contract of the fuel allocation command service
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public interface FuelAllocationCommandService {

    /**
     * registers a fuel allocation validating the business rules of the fuel tank
     *
     * @param command the create fuel allocation command
     * @return the created fuel allocation or the application error that rejected it
     */
    Result<FuelAllocation, ApplicationError> handle(CreateFuelAllocationCommand command);
}
