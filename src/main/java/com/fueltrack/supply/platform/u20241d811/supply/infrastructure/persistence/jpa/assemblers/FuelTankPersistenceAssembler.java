package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.assemblers;

import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.embeddables.FuelVolumePersistenceEmbeddable;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities.FuelTankPersistenceEntity;

/**
 * assembler between the fuel tank aggregate and its persistence entity
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public final class FuelTankPersistenceAssembler {

    private FuelTankPersistenceAssembler() {
    }

    public static FuelTank toDomainFromPersistence(FuelTankPersistenceEntity entity) {
        return FuelTank.reconstitute(
                entity.getId(),
                entity.getTankCode(),
                entity.getLocationCode(),
                entity.getAvailableVolume().toValueObject(),
                entity.getActiveAllocationId(),
                entity.getVersion());
    }

    public static FuelTankPersistenceEntity toPersistenceFromDomain(FuelTank fuelTank) {
        var entity = new FuelTankPersistenceEntity();
        entity.setTankCode(fuelTank.getTankCode());
        entity.setLocationCode(fuelTank.getLocationCode());
        updatePersistenceFromDomain(entity, fuelTank);
        return entity;
    }

    public static void updatePersistenceFromDomain(FuelTankPersistenceEntity entity, FuelTank fuelTank) {
        entity.setAvailableVolume(FuelVolumePersistenceEmbeddable.fromValueObject(fuelTank.getAvailableVolume()));
        entity.setActiveAllocationId(fuelTank.getActiveAllocationId());
    }
}
