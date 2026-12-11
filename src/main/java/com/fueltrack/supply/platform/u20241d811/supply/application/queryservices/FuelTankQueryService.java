package com.fueltrack.supply.platform.u20241d811.supply.application.queryservices;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.queries.GetAllFuelTanksQuery;

import java.util.List;

/**
 * contract of the fuel tank query service
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public interface FuelTankQueryService {

    /**
     * gets all the fuel tanks
     *
     * @param query the get all fuel tanks query
     * @return the list of fuel tanks
     */
    List<FuelTank> handle(GetAllFuelTanksQuery query);
}
