package com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects;

/**
 * value object for the customer code with three uppercase letters and three digits
 *
 * @param value the customer code, for example MIN583
 * @author Rodrigo Andree Saavedra Flores
 */
public record CustomerCode(String value) {

    /** regular expression of a valid customer code */
    public static final String PATTERN = "^[A-Z]{3}[0-9]{3}$";

    /**
     * validates the customer code
     *
     * @throws IllegalArgumentException when the code is blank or does not follow the format
     */
    public CustomerCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.customer-code.required");
        }
        if (!value.matches(PATTERN)) {
            throw new IllegalArgumentException("validation.customer-code.pattern");
        }
    }
}
