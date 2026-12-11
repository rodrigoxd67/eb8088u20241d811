package com.fueltrack.supply.platform.u20241d811.supply.domain.model.events;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;

import java.time.LocalDateTime;

/**
 * domain event published after a fuel allocation gets its id and before the transaction is committed
 *
 * @param tankId          the id of the fuel tank
 * @param allocationId    the id of the new fuel allocation
 * @param requestedVolume the requested volume to commit in the tank
 * @param requestedAt     the request date and time
 * @author Rodrigo Andree Saavedra Flores
 */
public record FuelAllocationCreatedEvent(
        Long tankId,
        Long allocationId,
        FuelVolume requestedVolume,
        LocalDateTime requestedAt) {
}
