package com.fueltrack.supply.platform.u20241d811.supply.application.internal.commandservices;

import com.fueltrack.supply.platform.u20241d811.shared.application.result.ApplicationError;
import com.fueltrack.supply.platform.u20241d811.shared.application.result.Result;
import com.fueltrack.supply.platform.u20241d811.supply.application.commandservices.FuelAllocationCommandService;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelTankNotFoundException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelTankUnavailableException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.FuelVolumeUnitMismatchException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.exceptions.InsufficientFuelVolumeException;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.aggregates.FuelAllocation;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands.CreateFuelAllocationCommand;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelAllocationRepository;
import com.fueltrack.supply.platform.u20241d811.supply.domain.repositories.FuelTankRepository;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

/**
 * implementation of the fuel allocation command service
 *
 * <p>the validation order is not found, unavailable tank, different unit and insufficient volume,
 * any failure after the writes start marks the transaction as rollback only</p>
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Service
public class FuelAllocationCommandServiceImpl implements FuelAllocationCommandService {

    private static final String FUEL_TANK = "FUEL_TANK";
    private static final String FUEL_TANK_UNAVAILABLE = "FUEL_TANK_UNAVAILABLE";
    private static final String UNIT_MISMATCH = "FUEL_VOLUME_UNIT_MISMATCH";
    private static final String INSUFFICIENT_VOLUME = "INSUFFICIENT_FUEL_VOLUME";
    private static final String CONCURRENCY = "CONCURRENCY";

    private final FuelAllocationRepository fuelAllocationRepository;
    private final FuelTankRepository fuelTankRepository;

    /**
     * creates the service with its repositories
     *
     * @param fuelAllocationRepository the fuel allocation repository
     * @param fuelTankRepository       the fuel tank repository
     */
    public FuelAllocationCommandServiceImpl(FuelAllocationRepository fuelAllocationRepository,
                                            FuelTankRepository fuelTankRepository) {
        this.fuelAllocationRepository = fuelAllocationRepository;
        this.fuelTankRepository = fuelTankRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Result<FuelAllocation, ApplicationError> handle(CreateFuelAllocationCommand command) {
        var fuelTank = fuelTankRepository.findById(command.tankId());
        if (fuelTank.isEmpty()) {
            return Result.failure(ApplicationError.notFound(FUEL_TANK, command.tankId().toString()));
        }
        var tank = fuelTank.get();
        if (!tank.isEligibleForAllocation()) {
            return Result.failure(ApplicationError.conflict(FUEL_TANK_UNAVAILABLE, "Fuel tank is unavailable"));
        }
        if (!tank.hasSameUnitAs(command.requestedVolume())) {
            return Result.failure(ApplicationError.unprocessable(UNIT_MISMATCH, "Requested volume unit does not match the tank unit"));
        }
        if (!tank.canCover(command.requestedVolume())) {
            return Result.failure(ApplicationError.unprocessable(INSUFFICIENT_VOLUME, "Insufficient available fuel volume"));
        }
        try {
            var fuelAllocation = fuelAllocationRepository.save(new FuelAllocation(command));
            return Result.success(fuelAllocation);
        } catch (FuelTankNotFoundException exception) {
            return rollbackWith(ApplicationError.notFound(FUEL_TANK, command.tankId().toString()));
        } catch (FuelTankUnavailableException exception) {
            return rollbackWith(ApplicationError.conflict(FUEL_TANK_UNAVAILABLE, exception.getMessage()));
        } catch (FuelVolumeUnitMismatchException exception) {
            return rollbackWith(ApplicationError.unprocessable(UNIT_MISMATCH, exception.getMessage()));
        } catch (InsufficientFuelVolumeException exception) {
            return rollbackWith(ApplicationError.unprocessable(INSUFFICIENT_VOLUME, exception.getMessage()));
        } catch (OptimisticLockingFailureException exception) {
            return rollbackWith(ApplicationError.conflict(CONCURRENCY, "Fuel tank was modified by a concurrent allocation"));
        } catch (RuntimeException exception) {
            return rollbackWith(ApplicationError.unexpected("fuel-allocation-command-service", exception.getMessage()));
        }
    }

    private Result<FuelAllocation, ApplicationError> rollbackWith(ApplicationError error) {
        TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
        return Result.failure(error);
    }
}
