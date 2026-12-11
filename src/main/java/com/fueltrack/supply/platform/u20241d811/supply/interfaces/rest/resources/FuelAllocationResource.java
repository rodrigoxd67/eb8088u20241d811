package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.resources.FuelVolumeResource;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

/**
 * response resource of a registered fuel allocation
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Schema(name = "FuelAllocationResponse")
public record FuelAllocationResource(
        Long id,
        Long tankId,
        String customerCode,
        FuelVolumeResource requestedVolume,
        @Schema(type = "string", example = "2026-12-01 07:00:00")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        String allocationStatus) {
}
