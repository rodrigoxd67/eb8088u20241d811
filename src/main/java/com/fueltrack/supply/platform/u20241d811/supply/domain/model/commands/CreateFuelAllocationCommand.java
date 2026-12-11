package com.fueltrack.supply.platform.u20241d811.supply.domain.model.commands;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.CustomerCode;

import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * command to register a fuel allocation over a fuel tank
 *
 * @param tankId          the id of the fuel tank, required and positive
 * @param customerCode    the customer code, three uppercase letters and three digits
 * @param requestedVolume the requested volume, required and strictly positive
 * @param requestedAt     the request date and time, required and not after the current time in america/lima
 * @author Rodrigo Andree Saavedra Flores
 */
public record CreateFuelAllocationCommand(
        Long tankId,
        String customerCode,
        FuelVolume requestedVolume,
        LocalDateTime requestedAt) {

    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    /**
     * validates the command data before reaching the application layer
     *
     * @throws IllegalArgumentException when any field is invalid
     */
    public CreateFuelAllocationCommand {
        if (tankId == null) {
            throw new IllegalArgumentException("validation.tank-id.required");
        }
        if (tankId <= 0) {
            throw new IllegalArgumentException("validation.tank-id.positive");
        }
        if (customerCode == null || customerCode.isBlank()) {
            throw new IllegalArgumentException("validation.customer-code.required");
        }
        if (!customerCode.matches(CustomerCode.PATTERN)) {
            throw new IllegalArgumentException("validation.customer-code.pattern");
        }
        if (requestedVolume == null) {
            throw new IllegalArgumentException("validation.requested-volume.required");
        }
        if (!requestedVolume.isPositive()) {
            throw new IllegalArgumentException("validation.requested-volume.positive");
        }
        if (requestedAt == null) {
            throw new IllegalArgumentException("validation.requested-at.required");
        }
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("validation.requested-at.future");
        }
    }
}
