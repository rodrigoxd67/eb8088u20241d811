package com.fueltrack.supply.platform.u20241d811.supply.application.internal.eventhandlers;

import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelTankNotFoundException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.events.FuelAllocationCreatedEvent;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelTankRepository;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * synchronous handler of the fuel allocation created event
 *
 * <p>it runs in the same transaction of the allocation register, so any failure rolls back
 * the allocation and the tank update together</p>
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Service
public class FuelAllocationCreatedEventHandler {

    private final FuelTankRepository fuelTankRepository;

    /**
     * creates the handler with its repository
     *
     * @param fuelTankRepository the fuel tank repository
     */
    public FuelAllocationCreatedEventHandler(FuelTankRepository fuelTankRepository) {
        this.fuelTankRepository = fuelTankRepository;
    }

    /**
     * commits the requested volume in the tank and occupies its pump
     *
     * <p>if the allocation was already processed it finishes without changes, otherwise the tank
     * revalidates eligibility, unit and available volume before subtracting the volume</p>
     *
     * @param event the fuel allocation created event
     */
    @EventListener
    @Transactional(propagation = Propagation.MANDATORY)
    public void on(FuelAllocationCreatedEvent event) {
        var fuelTank = fuelTankRepository.findById(event.tankId())
                .orElseThrow(() -> new FuelTankNotFoundException(event.tankId()));
        if (fuelTank.hasProcessedAllocation(event.allocationId())) {
            return;
        }
        fuelTank.commitAllocation(event.allocationId(), event.requestedVolume());
        fuelTankRepository.save(fuelTank);
    }
}
