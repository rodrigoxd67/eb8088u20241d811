package com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions;

/**
 * exception raised when a fuel tank does not exist
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public class FuelTankNotFoundException extends RuntimeException {

    /**
     * creates the exception for the given tank id
     *
     * @param tankId the id of the missing tank
     */
    public FuelTankNotFoundException(Long tankId) {
        super("Fuel tank not found: %s".formatted(tankId));
    }
}
