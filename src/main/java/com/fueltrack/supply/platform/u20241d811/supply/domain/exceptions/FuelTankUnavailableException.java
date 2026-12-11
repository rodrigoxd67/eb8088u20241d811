package com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions;

/**
 * exception raised when a fuel tank is not eligible for a new allocation
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public class FuelTankUnavailableException extends RuntimeException {

    /**
     * creates the exception for the given tank id
     *
     * @param tankId the id of the unavailable tank
     */
    public FuelTankUnavailableException(Long tankId) {
        super("Fuel tank is unavailable: %s".formatted(tankId));
    }
}
