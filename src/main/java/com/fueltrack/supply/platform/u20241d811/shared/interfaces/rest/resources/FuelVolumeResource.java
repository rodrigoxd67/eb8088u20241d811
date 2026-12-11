package com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

/**
 * resource that represents a fuel volume in requests and responses
 *
 * @param amount the volume amount as a number
 * @param unit   the volume unit, l or m3
 * @author Rodrigo Andree Saavedra Flores
 */
@Schema(name = "FuelVolume", description = "fuel volume with amount and unit")
public record FuelVolumeResource(
        @Schema(description = "volume amount with up to two decimals", example = "3250.50")
        BigDecimal amount,
        @Schema(description = "volume unit", example = "L", allowableValues = {"L", "M3"})
        String unit) {
}
