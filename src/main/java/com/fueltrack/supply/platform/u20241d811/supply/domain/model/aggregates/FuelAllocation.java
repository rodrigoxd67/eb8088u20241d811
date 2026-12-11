package com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.CreateFuelAllocationCommand;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.events.FuelAllocationCreatedEvent;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.AllocationStatus;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.CustomerCode;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * fuel allocation aggregate root that represents a customer request over a fuel tank
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Getter
public class FuelAllocation extends AbstractDomainAggregateRoot<FuelAllocation> {

    private Long id;
    private Long tankId;
    private CustomerCode customerCode;
    private FuelVolume requestedVolume;
    private AllocationStatus allocationStatus;
    private LocalDateTime requestedAt;

    /**
     * creates a new pending fuel allocation from the command
     *
     * @param command the create fuel allocation command
     */
    public FuelAllocation(CreateFuelAllocationCommand command) {
        this.tankId = command.tankId();
        this.customerCode = new CustomerCode(command.customerCode());
        this.requestedVolume = command.requestedVolume();
        this.requestedAt = command.requestedAt();
        this.allocationStatus = AllocationStatus.PENDING;
    }

    private FuelAllocation() {
    }

    /**
     * rebuilds a fuel allocation from persisted data
     *
     * @param id               the allocation id
     * @param tankId           the fuel tank id
     * @param customerCode     the customer code
     * @param requestedVolume  the requested volume
     * @param allocationStatus the allocation status
     * @param requestedAt      the request date and time
     * @return the rebuilt fuel allocation
     */
    public static FuelAllocation reconstitute(Long id, Long tankId, CustomerCode customerCode, FuelVolume requestedVolume,
                                              AllocationStatus allocationStatus, LocalDateTime requestedAt) {
        var fuelAllocation = new FuelAllocation();
        fuelAllocation.id = id;
        fuelAllocation.tankId = tankId;
        fuelAllocation.customerCode = customerCode;
        fuelAllocation.requestedVolume = requestedVolume;
        fuelAllocation.allocationStatus = allocationStatus;
        fuelAllocation.requestedAt = requestedAt;
        return fuelAllocation;
    }

    /**
     * registers the created event once the allocation already has its generated id
     *
     * @throws IllegalStateException when the allocation was not persisted yet
     */
    public void registerCreatedEvent() {
        if (id == null) {
            throw new IllegalStateException("Fuel allocation must have an id before publishing its created event");
        }
        registerDomainEvent(new FuelAllocationCreatedEvent(tankId, id, requestedVolume, requestedAt));
    }
}
