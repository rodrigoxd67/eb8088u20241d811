package com.fueltrack.supply.platform.u20241d811.supply.domain.repositories;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;

/**
 * domain repository for fuel allocations
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public interface FuelAllocationRepository {

    /**
     * saves a fuel allocation and publishes its domain events
     *
     * @param fuelAllocation the fuel allocation to save
     * @return the saved fuel allocation with its generated id
     */
    FuelAllocation save(FuelAllocation fuelAllocation);
}
