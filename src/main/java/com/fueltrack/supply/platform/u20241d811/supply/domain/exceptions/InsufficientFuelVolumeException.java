package com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions;

/**
 * exception raised when the requested volume exceeds the available volume of the tank
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public class InsufficientFuelVolumeException extends RuntimeException {

    /**
     * creates the exception for the given tank id
     *
     * @param tankId the id of the tank
     */
    public InsufficientFuelVolumeException(Long tankId) {
        super("Insufficient available fuel volume in fuel tank: %s".formatted(tankId));
    }
}
