package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.adapters;

import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelTankNotFoundException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelTankRepository;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.assemblers.FuelTankPersistenceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities.FuelTankPersistenceEntity;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.repositories.FuelTankPersistenceRepository;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * repository adapter of fuel tanks, it keeps the version of the original read when updating
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Repository
public class FuelTankRepositoryImpl implements FuelTankRepository {

    private final FuelTankPersistenceRepository persistenceRepository;

    public FuelTankRepositoryImpl(FuelTankPersistenceRepository persistenceRepository) {
        this.persistenceRepository = persistenceRepository;
    }

    @Override
    public FuelTank save(FuelTank fuelTank) {
        if (fuelTank.getId() == null) {
            var saved = persistenceRepository.save(FuelTankPersistenceAssembler.toPersistenceFromDomain(fuelTank));
            return FuelTankPersistenceAssembler.toDomainFromPersistence(saved);
        }
        var entity = persistenceRepository.findById(fuelTank.getId())
                .orElseThrow(() -> new FuelTankNotFoundException(fuelTank.getId()));
        if (!Objects.equals(entity.getVersion(), fuelTank.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(FuelTankPersistenceEntity.class, fuelTank.getId());
        }
        FuelTankPersistenceAssembler.updatePersistenceFromDomain(entity, fuelTank);
        var saved = persistenceRepository.saveAndFlush(entity);
        return FuelTankPersistenceAssembler.toDomainFromPersistence(saved);
    }

    @Override
    public Optional<FuelTank> findById(Long id) {
        return persistenceRepository.findById(id).map(FuelTankPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<FuelTank> findAll() {
        return persistenceRepository.findAll().stream()
                .map(FuelTankPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public boolean isEmpty() {
        return persistenceRepository.count() == 0;
    }
}
