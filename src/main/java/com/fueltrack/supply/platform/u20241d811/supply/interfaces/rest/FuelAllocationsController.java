package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest;

import com.fueltrack.supply.platform.u20241d811.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.application.commandservices.FuelAllocationCommandService;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources.CreateFuelAllocationResource;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform.CreateFuelAllocationCommandFromResourceAssembler;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform.FuelAllocationResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * rest controller that registers fuel allocations
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@RestController
@RequestMapping(value = "/api/v1/fuel-allocations", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Fuel Allocations", description = "Fuel allocation endpoints")
public class FuelAllocationsController {

    private final FuelAllocationCommandService fuelAllocationCommandService;

    public FuelAllocationsController(FuelAllocationCommandService fuelAllocationCommandService) {
        this.fuelAllocationCommandService = fuelAllocationCommandService;
    }

    @PostMapping
    @Operation(summary = "Register a fuel allocation", description = "Registers a pending fuel allocation over an available fuel tank.")
    public ResponseEntity<?> createFuelAllocation(
            @RequestBody CreateFuelAllocationResource resource,
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var command = CreateFuelAllocationCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = fuelAllocationCommandService.handle(command);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                FuelAllocationResourceFromEntityAssembler::toResourceFromEntity,
                HttpStatus.CREATED);
    }
}
