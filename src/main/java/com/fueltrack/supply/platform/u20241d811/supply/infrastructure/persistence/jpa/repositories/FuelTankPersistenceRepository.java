package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.repositories;

import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities.FuelTankPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * spring data repository of fuel tank persistence entities
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Repository
public interface FuelTankPersistenceRepository extends JpaRepository<FuelTankPersistenceEntity, Long> {
}
