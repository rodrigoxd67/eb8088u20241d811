package com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects;

/**
 * units of measure supported for fuel volumes
 *
 * <p>l represents liters and m3 represents cubic meters, no conversions are applied between them</p>
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public enum VolumeUnit {
    L,
    M3;

    /**
     * resolves a volume unit from its exact text value
     *
     * @param value the unit text, it must be exactly l or m3 in uppercase
     * @return the matching volume unit
     * @throws IllegalArgumentException when the value is blank or is not a supported unit
     */
    public static VolumeUnit fromValue(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.fuel-volume.unit.required");
        }
        for (var unit : values()) {
            if (unit.name().equals(value)) {
                return unit;
            }
        }
        throw new IllegalArgumentException("validation.fuel-volume.unit.invalid");
    }
}
