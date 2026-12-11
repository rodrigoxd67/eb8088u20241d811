package com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions;

/**
 * exception raised when the requested volume unit does not match the tank unit
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public class FuelVolumeUnitMismatchException extends RuntimeException {

    /**
     * creates the exception for the given tank id
     *
     * @param tankId the id of the tank
     */
    public FuelVolumeUnitMismatchException(Long tankId) {
        super("Requested volume unit does not match the unit of fuel tank: %s".formatted(tankId));
    }
}
