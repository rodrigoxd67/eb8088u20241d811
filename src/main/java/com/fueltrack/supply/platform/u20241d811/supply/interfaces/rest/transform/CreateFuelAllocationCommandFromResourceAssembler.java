package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.transform.FuelVolumeResourceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.CreateFuelAllocationCommand;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources.CreateFuelAllocationResource;

/**
 * assembler from the create fuel allocation resource to its command
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class CreateFuelAllocationCommandFromResourceAssembler {

    private CreateFuelAllocationCommandFromResourceAssembler() {
    }

    public static CreateFuelAllocationCommand toCommandFromResource(CreateFuelAllocationResource resource) {
        return new CreateFuelAllocationCommand(
                resource.tankId(),
                resource.customerCode(),
                FuelVolumeResourceAssembler.toValueObjectFromResource(resource.requestedVolume()),
                resource.requestedAt());
    }
}
