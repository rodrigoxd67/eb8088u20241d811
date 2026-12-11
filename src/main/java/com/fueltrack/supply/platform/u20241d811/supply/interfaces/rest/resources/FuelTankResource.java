package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.resources.FuelVolumeResource;
import io.swagger.v3.oas.annotations.media.Schema;

/**
 * response resource of a fuel tank with its calculated status
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Schema(name = "FuelTankResponse")
public record FuelTankResource(
        Long id,
        String tankCode,
        String locationCode,
        FuelVolumeResource availableVolume,
        Long activeAllocationId,
        String tankStatus) {
}
