package com.fueltrack.supply.platform.u20241d811.supply.application.internal.commandservices;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.VolumeUnit;
import com.fueltrack.supply.platform.u20241d811.supply.application.commandservices.FuelTankCommandService;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelTank;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.SeedFuelTanksCommand;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.TankCode;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelTankRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * implementation of the fuel tank command service
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Service
public class FuelTankCommandServiceImpl implements FuelTankCommandService {

    private final FuelTankRepository fuelTankRepository;

    /**
     * creates the service with its repository
     *
     * @param fuelTankRepository the fuel tank repository
     */
    public FuelTankCommandServiceImpl(FuelTankRepository fuelTankRepository) {
        this.fuelTankRepository = fuelTankRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public void handle(SeedFuelTanksCommand command) {
        if (!fuelTankRepository.isEmpty()) {
            return;
        }
        List.of(
                new FuelTank(new TankCode("FT-530001"), "LIM01", new FuelVolume(new BigDecimal("15000"), VolumeUnit.L)),
                new FuelTank(new TankCode("FT-530002"), "LIM02", new FuelVolume(new BigDecimal("42.5"), VolumeUnit.M3)),
                new FuelTank(new TankCode("FT-530003"), "LIM03", new FuelVolume(new BigDecimal("0"), VolumeUnit.L)),
                new FuelTank(new TankCode("FT-530004"), "LIM04", new FuelVolume(new BigDecimal("7850.75"), VolumeUnit.L))
        ).forEach(fuelTankRepository::save);
    }
}
