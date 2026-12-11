package com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest;

import com.fueltrack.supply.platform.u20241d811.supply.application.queryservices.FuelTankQueryService;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.queries.GetAllFuelTanksQuery;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.resources.FuelTankResource;
import com.fueltrack.supply.platform.u20241d811.supply.interfaces.rest.transform.FuelTankResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * rest controller that exposes the fuel tanks
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@RestController
@RequestMapping(value = "/api/v1/fuel-tanks", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Fuel Tanks", description = "Fuel tank query endpoints")
public class FuelTanksController {

    private final FuelTankQueryService fuelTankQueryService;

    public FuelTanksController(FuelTankQueryService fuelTankQueryService) {
        this.fuelTankQueryService = fuelTankQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all fuel tanks", description = "Returns all the fuel tanks with their calculated status.")
    public ResponseEntity<List<FuelTankResource>> getAllFuelTanks(
            @RequestHeader(value = "Accept-Language", required = false) String acceptLanguage) {
        var fuelTanks = fuelTankQueryService.handle(new GetAllFuelTanksQuery());
        var resources = fuelTanks.stream()
                .map(FuelTankResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}
