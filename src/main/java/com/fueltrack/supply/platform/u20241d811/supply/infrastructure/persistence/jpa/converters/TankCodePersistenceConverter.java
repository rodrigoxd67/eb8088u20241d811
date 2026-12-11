package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.converters;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.TankCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * converter between the tank code value object and its database column
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Converter(autoApply = false)
public class TankCodePersistenceConverter implements AttributeConverter<TankCode, String> {

    @Override
    public String convertToDatabaseColumn(TankCode attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public TankCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new TankCode(dbData);
    }
}
