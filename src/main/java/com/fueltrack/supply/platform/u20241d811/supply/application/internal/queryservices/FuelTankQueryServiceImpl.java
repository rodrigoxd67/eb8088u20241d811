package com.fueltrack.supply.platform.u20241d811.supply.application.internal.queryservices;

import com.fueltrack.supply.platform.u20241d811.supply.application.queryservices.FuelTankQueryService;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.queries.GetAllFuelTanksQuery;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelTankRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * implementation of the fuel tank query service
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Service
public class FuelTankQueryServiceImpl implements FuelTankQueryService {

    private final FuelTankRepository fuelTankRepository;

    /**
     * creates the service with its repository
     *
     * @param fuelTankRepository the fuel tank repository
     */
    public FuelTankQueryServiceImpl(FuelTankRepository fuelTankRepository) {
        this.fuelTankRepository = fuelTankRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional(readOnly = true)
    public List<FuelTank> handle(GetAllFuelTanksQuery query) {
        return fuelTankRepository.findAll();
    }
}
