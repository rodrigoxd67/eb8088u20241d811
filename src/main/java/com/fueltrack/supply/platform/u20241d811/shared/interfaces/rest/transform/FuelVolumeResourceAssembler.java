package com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.transform;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.VolumeUnit;
import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.resources.FuelVolumeResource;

/**
 * assembler that converts between the fuel volume resource and the fuel volume value object
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class FuelVolumeResourceAssembler {

    private FuelVolumeResourceAssembler() {
    }

    /**
     * converts a fuel volume value object into its resource
     *
     * @param fuelVolume the value object
     * @return the fuel volume resource
     */
    public static FuelVolumeResource toResourceFromValueObject(FuelVolume fuelVolume) {
        return new FuelVolumeResource(fuelVolume.amount(), fuelVolume.unit().name());
    }

    /**
     * converts a fuel volume resource into the value object
     *
     * @param resource the fuel volume resource, it can be null
     * @return the value object or null when the resource is null
     * @throws IllegalArgumentException when the amount or the unit are invalid
     */
    public static FuelVolume toValueObjectFromResource(FuelVolumeResource resource) {
        if (resource == null) {
            return null;
        }
        return new FuelVolume(resource.amount(), VolumeUnit.fromValue(resource.unit()));
    }
}
