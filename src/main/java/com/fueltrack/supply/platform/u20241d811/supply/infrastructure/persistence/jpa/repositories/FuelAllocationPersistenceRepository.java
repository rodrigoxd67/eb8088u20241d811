package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.repositories;

import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities.FuelAllocationPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * spring data repository of fuel allocation persistence entities
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Repository
public interface FuelAllocationPersistenceRepository extends JpaRepository<FuelAllocationPersistenceEntity, Long> {
}
