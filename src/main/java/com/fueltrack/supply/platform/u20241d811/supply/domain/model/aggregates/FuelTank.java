package com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelTankUnavailableException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelVolumeUnitMismatchException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.InsufficientFuelVolumeException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.TankCode;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.TankStatus;
import lombok.Getter;

/**
 * fuel tank aggregate root that controls the available volume and the occupation of its single pump
 *
 * <p>the tank status is calculated and never persisted, the version keeps the value of the original read
 * so the persistence layer can apply optimistic locking</p>
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Getter
public class FuelTank extends AbstractDomainAggregateRoot<FuelTank> {

    private Long id;
    private TankCode tankCode;
    private String locationCode;
    private FuelVolume availableVolume;
    private Long activeAllocationId;
    private Long version;

    /**
     * creates a new fuel tank without an active allocation
     *
     * @param tankCode        the unique tank code
     * @param locationCode    the distribution center location code
     * @param availableVolume the volume available for new allocations
     * @throws IllegalArgumentException when a required value is missing
     */
    public FuelTank(TankCode tankCode, String locationCode, FuelVolume availableVolume) {
        if (tankCode == null) {
            throw new IllegalArgumentException("validation.tank-code.required");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("validation.location-code.required");
        }
        if (availableVolume == null) {
            throw new IllegalArgumentException("validation.available-volume.required");
        }
        this.tankCode = tankCode;
        this.locationCode = locationCode;
        this.availableVolume = availableVolume;
        this.activeAllocationId = null;
    }

    /**
     * rebuilds a fuel tank from persisted data
     *
     * @param id                 the tank id
     * @param tankCode           the tank code
     * @param locationCode       the location code
     * @param availableVolume    the available volume
     * @param activeAllocationId the active allocation id, it can be null
     * @param version            the version of the original read
     * @return the rebuilt fuel tank
     */
    public static FuelTank reconstitute(Long id, TankCode tankCode, String locationCode, FuelVolume availableVolume,
                                        Long activeAllocationId, Long version) {
        var fuelTank = new FuelTank(tankCode, locationCode, availableVolume);
        fuelTank.id = id;
        fuelTank.activeAllocationId = activeAllocationId;
        fuelTank.version = version;
        return fuelTank;
    }

    /**
     * calculates the tank status, available when there is volume and the pump is free
     *
     * @return available or unavailable
     */
    public TankStatus getTankStatus() {
        return availableVolume.isPositive() && activeAllocationId == null
                ? TankStatus.AVAILABLE
                : TankStatus.UNAVAILABLE;
    }

    /**
     * checks if the tank can receive a new allocation
     *
     * @return true only when the status is available
     */
    public boolean isEligibleForAllocation() {
        return getTankStatus() == TankStatus.AVAILABLE;
    }

    /**
     * checks if the requested volume uses the same unit configured in the tank
     *
     * @param requestedVolume the requested volume
     * @return true when the units are exactly the same
     */
    public boolean hasSameUnitAs(FuelVolume requestedVolume) {
        return availableVolume.hasSameUnitAs(requestedVolume);
    }

    /**
     * checks if the available volume covers the requested volume
     *
     * @param requestedVolume the requested volume with the same unit of the tank
     * @return true when the requested amount does not exceed the available amount
     */
    public boolean canCover(FuelVolume requestedVolume) {
        return !requestedVolume.isGreaterThan(availableVolume);
    }

    /**
     * checks if an allocation was already processed by this tank
     *
     * @param allocationId the allocation id to check
     * @return true when the allocation is the active allocation of the tank
     */
    public boolean hasProcessedAllocation(Long allocationId) {
        return allocationId != null && allocationId.equals(activeAllocationId);
    }

    /**
     * commits the requested volume and occupies the pump with the given allocation
     *
     * @param allocationId    the id of the allocation that occupies the pump
     * @param requestedVolume the volume to subtract from the available volume
     * @throws FuelTankUnavailableException     when the tank is not eligible
     * @throws FuelVolumeUnitMismatchException  when the units are different
     * @throws InsufficientFuelVolumeException  when the requested volume exceeds the available volume
     */
    public void commitAllocation(Long allocationId, FuelVolume requestedVolume) {
        if (!isEligibleForAllocation()) {
            throw new FuelTankUnavailableException(id);
        }
        if (!hasSameUnitAs(requestedVolume)) {
            throw new FuelVolumeUnitMismatchException(id);
        }
        if (!canCover(requestedVolume)) {
            throw new InsufficientFuelVolumeException(id);
        }
        this.availableVolume = availableVolume.subtract(requestedVolume);
        this.activeAllocationId = allocationId;
    }
}
