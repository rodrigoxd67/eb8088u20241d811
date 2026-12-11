package com.fueltrack.supply.platform.u20241d811.supply.infrastructure.persistence.jpa.converters;

import com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects.CustomerCode;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * converter between the customer code value object and its database column
 *
 * @author Rodrigo Andree Saavedra Flores
 */
@Converter(autoApply = false)
public class CustomerCodePersistenceConverter implements AttributeConverter<CustomerCode, String> {

    @Override
    public String convertToDatabaseColumn(CustomerCode attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public CustomerCode convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new CustomerCode(dbData);
    }
}
