package com.fueltrack.supply.platform.u20241d811.supply.domain.repositories;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;

import java.util.List;
import java.util.Optional;

/**
 * domain repository for fuel tanks
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public interface FuelTankRepository {

    /**
     * saves a new fuel tank or updates an existing one keeping the version of the original read
     *
     * @param fuelTank the fuel tank to save
     * @return the saved fuel tank
     */
    FuelTank save(FuelTank fuelTank);

    /**
     * finds a fuel tank by id
     *
     * @param id the tank id
     * @return the fuel tank if it exists
     */
    Optional<FuelTank> findById(Long id);

    /**
     * finds all the fuel tanks
     *
     * @return the list of fuel tanks
     */
    List<FuelTank> findAll();

    /**
     * checks if there are no fuel tanks stored
     *
     * @return true when the fuel tanks table is empty
     */
    boolean isEmpty();
}
