package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities;

import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.embeddables.FuelVolumePersistenceEmbeddable;
import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.TankCode;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.converters.TankCodePersistenceConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * persistence entity of the fuel tank with optimistic locking
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Entity
@Table(name = "fuel_tanks")
@Getter
@Setter
@NoArgsConstructor
public class FuelTankPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = TankCodePersistenceConverter.class)
    @Column(name = "tank_code", nullable = false, unique = true, length = 9)
    private TankCode tankCode;

    @Column(name = "location_code", nullable = false)
    private String locationCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "available_volume_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "available_volume_unit", nullable = false, length = 2))
    })
    private FuelVolumePersistenceEmbeddable availableVolume;

    @Column(name = "active_allocation_id")
    private Long activeAllocationId;

    @Version
    private Long version;
}
