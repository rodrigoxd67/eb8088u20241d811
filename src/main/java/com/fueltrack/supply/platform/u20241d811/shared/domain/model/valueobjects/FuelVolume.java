package com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * immutable value object that represents a fuel volume with its amount and unit
 *
 * <p>the amount must be non negative and representable in decimal(15,2) without rounding,
 * two volumes are equivalent when they have the same numeric value and unit regardless of the decimal scale</p>
 *
 * @param amount the volume amount, non negative and with at most two significant decimals
 * @param unit   the volume unit, l or m3
 * @author Rodrigo Andree Saavedra Flores
 */
public record FuelVolume(BigDecimal amount, VolumeUnit unit) {

    private static final int MAX_DECIMALS = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    /**
     * validates the amount and the unit of the fuel volume
     *
     * @throws IllegalArgumentException when the amount or the unit are invalid
     */
    public FuelVolume {
        if (amount == null) {
            throw new IllegalArgumentException("validation.fuel-volume.amount.required");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("validation.fuel-volume.amount.non-negative");
        }
        var normalizedAmount = amount.stripTrailingZeros();
        if (normalizedAmount.scale() > MAX_DECIMALS) {
            throw new IllegalArgumentException("validation.fuel-volume.amount.scale");
        }
        if (normalizedAmount.precision() - normalizedAmount.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("validation.fuel-volume.amount.precision");
        }
        if (unit == null) {
            throw new IllegalArgumentException("validation.fuel-volume.unit.required");
        }
    }

    /**
     * checks if the amount is strictly greater than zero
     *
     * @return true when the amount is positive
     */
    public boolean isPositive() {
        return amount.signum() > 0;
    }

    /**
     * checks if another volume uses exactly the same unit
     *
     * @param other the volume to compare
     * @return true when both volumes have the same unit
     */
    public boolean hasSameUnitAs(FuelVolume other) {
        return other != null && unit == other.unit;
    }

    /**
     * checks if this volume is greater than another volume of the same unit
     *
     * @param other the volume to compare
     * @return true when this amount is greater than the other amount
     * @throws IllegalArgumentException when the units are different
     */
    public boolean isGreaterThan(FuelVolume other) {
        requireSameUnit(other);
        return amount.compareTo(other.amount) > 0;
    }

    /**
     * subtracts another volume and returns a new instance
     *
     * @param other the volume to subtract, it must have the same unit
     * @return a new fuel volume with the remaining amount
     * @throws IllegalArgumentException when the units are different or the result is negative
     */
    public FuelVolume subtract(FuelVolume other) {
        requireSameUnit(other);
        var remainingAmount = amount.subtract(other.amount);
        if (remainingAmount.signum() < 0) {
            throw new IllegalArgumentException("validation.fuel-volume.subtract.negative");
        }
        return new FuelVolume(remainingAmount, unit);
    }

    private void requireSameUnit(FuelVolume other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("validation.fuel-volume.unit.mismatch");
        }
    }

    /**
     * compares two volumes by numeric value and unit ignoring the decimal scale
     *
     * @param object the object to compare
     * @return true when both volumes are equivalent
     */
    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof FuelVolume other)) {
            return false;
        }
        return unit == other.unit && amount.compareTo(other.amount) == 0;
    }

    /**
     * builds a hash code consistent with equals using the normalized amount
     *
     * @return the hash code of the volume
     */
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
