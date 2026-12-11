package com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.embeddables;

import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.FuelVolume;
import com.fueltrack.supply.platform.u20241d811.shared.domain.model.valueobjects.VolumeUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * embeddable that stores a fuel volume in two columns, amount as decimal(15,2) and unit as text
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class FuelVolumePersistenceEmbeddable {

    @Column(precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(length = 2)
    private VolumeUnit unit;

    /**
     * creates the embeddable from the fuel volume value object
     *
     * @param fuelVolume the domain value object
     * @return the embeddable with the same amount and unit
     */
    public static FuelVolumePersistenceEmbeddable fromValueObject(FuelVolume fuelVolume) {
        return new FuelVolumePersistenceEmbeddable(fuelVolume.amount(), fuelVolume.unit());
    }

    /**
     * converts the embeddable back into the fuel volume value object
     *
     * @return the domain value object
     */
    public FuelVolume toValueObject() {
        return new FuelVolume(amount, unit);
    }
}
