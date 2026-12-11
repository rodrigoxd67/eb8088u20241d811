package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.adapters;

import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.events.DomainEventPublisher;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelAllocationRepository;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.assemblers.FuelAllocationPersistenceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.repositories.FuelAllocationPersistenceRepository;
import org.springframework.stereotype.Repository;

/**
 * repository adapter of fuel allocations, it publishes the created event once the id is generated
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Repository
public class FuelAllocationRepositoryImpl implements FuelAllocationRepository {

    private final FuelAllocationPersistenceRepository persistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public FuelAllocationRepositoryImpl(FuelAllocationPersistenceRepository persistenceRepository,
                                        DomainEventPublisher domainEventPublisher) {
        this.persistenceRepository = persistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public FuelAllocation save(FuelAllocation fuelAllocation) {
        var isNew = fuelAllocation.getId() == null;
        var entity = persistenceRepository.saveAndFlush(FuelAllocationPersistenceAssembler.toPersistenceFromDomain(fuelAllocation));
        var saved = FuelAllocationPersistenceAssembler.toDomainFromPersistence(entity);
        if (isNew) {
            saved.registerCreatedEvent();
        }
        domainEventPublisher.publishAndClearEvents(saved);
        return saved;
    }
}
