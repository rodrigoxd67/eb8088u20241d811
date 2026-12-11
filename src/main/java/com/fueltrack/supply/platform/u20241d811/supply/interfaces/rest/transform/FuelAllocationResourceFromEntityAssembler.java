package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.transform.FuelVolumeResourceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources.FuelAllocationResource;

/**
 * assembler from the fuel allocation aggregate to its resource
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class FuelAllocationResourceFromEntityAssembler {

    private FuelAllocationResourceFromEntityAssembler() {
    }

    public static FuelAllocationResource toResourceFromEntity(FuelAllocation entity) {
        return new FuelAllocationResource(
                entity.getId(),
                entity.getTankId(),
                entity.getCustomerCode().value(),
                FuelVolumeResourceAssembler.toResourceFromValueObject(entity.getRequestedVolume()),
                entity.getRequestedAt(),
                entity.getAllocationStatus().name());
    }
}
