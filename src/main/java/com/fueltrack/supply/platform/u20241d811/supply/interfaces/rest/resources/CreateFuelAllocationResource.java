package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.resources.FuelVolumeResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * request resource to register a fuel allocation
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Schema(name = "CreateFuelAllocationRequest")
public record CreateFuelAllocationResource(
        @Schema(example = "1") Long tankId,
        @Schema(example = "MIN583") String customerCode,
        FuelVolumeResource requestedVolume,
        @Schema(type = "string", example = "2026-12-01 07:00:00")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt) {
}
