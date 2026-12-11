package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.entities;

import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.embeddables.FuelVolumePersistenceEmbeddable;
import com.fueltrack.supply.platform.u20241d811.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.AllocationStatus;
import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.CustomerCode;
import com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.converters.CustomerCodePersistenceConverter;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * persistence entity of the fuel allocation
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Entity
@Table(name = "fuel_allocations")
@Getter
@Setter
@NoArgsConstructor
public class FuelAllocationPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "tank_id", nullable = false)
    private Long tankId;

    @Convert(converter = CustomerCodePersistenceConverter.class)
    @Column(name = "customer_code", nullable = false, length = 6)
    private CustomerCode customerCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_volume_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_volume_unit", nullable = false, length = 2))
    })
    private FuelVolumePersistenceEmbeddable requestedVolume;

    @Enumerated(EnumType.STRING)
    @Column(name = "allocation_status", nullable = false, length = 20)
    private AllocationStatus allocationStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
