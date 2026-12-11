package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.transform.FuelVolumeResourceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources.FuelTankResource;

/**
 * assembler from the fuel tank aggregate to its resource
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class FuelTankResourceFromEntityAssembler {

    private FuelTankResourceFromEntityAssembler() {
    }

    public static FuelTankResource toResourceFromEntity(FuelTank entity) {
        return new FuelTankResource(
                entity.getId(),
                entity.getTankCode().value(),
                entity.getLocationCode(),
                FuelVolumeResourceAssembler.toResourceFromValueObject(entity.getAvailableVolume()),
                entity.getActiveAllocationId(),
                entity.getTankStatus().name());
    }
}
