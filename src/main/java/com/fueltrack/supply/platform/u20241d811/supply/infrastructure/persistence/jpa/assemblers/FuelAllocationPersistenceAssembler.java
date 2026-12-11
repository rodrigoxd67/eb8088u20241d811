package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.assemblers;

import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.embeddables.FuelVolumePersistenceEmbeddable;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities.FuelAllocationPersistenceEntity;

/**
 * assembler between the fuel allocation aggregate and its persistence entity
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class FuelAllocationPersistenceAssembler {

    private FuelAllocationPersistenceAssembler() {
    }

    public static FuelAllocation toDomainFromPersistence(FuelAllocationPersistenceEntity entity) {
        return FuelAllocation.reconstitute(
                entity.getId(),
                entity.getTankId(),
                entity.getCustomerCode(),
                entity.getRequestedVolume().toValueObject(),
                entity.getAllocationStatus(),
                entity.getRequestedAt());
    }

    public static FuelAllocationPersistenceEntity toPersistenceFromDomain(FuelAllocation fuelAllocation) {
        var entity = new FuelAllocationPersistenceEntity();
        entity.setTankId(fuelAllocation.getTankId());
        entity.setCustomerCode(fuelAllocation.getCustomerCode());
        entity.setRequestedVolume(FuelVolumePersistenceEmbeddable.fromValueObject(fuelAllocation.getRequestedVolume()));
        entity.setAllocationStatus(fuelAllocation.getAllocationStatus());
        entity.setRequestedAt(fuelAllocation.getRequestedAt());
        return entity;
    }
}
