package com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects;

/**
 * value object for the unique code of a fuel tank with format ft-xxxxxx where x is a digit
 *
 * @param value the tank code, for example FT-530001
 * @author Rodrigo Andree Saavedra Flores
 */
public record TankCode(String value) {

    /** regular expression of a valid tank code */
    public static final String PATTERN = "^FT-[0-9]{6}$";

    /**
     * validates the tank code
     *
     * @throws IllegalArgumentException when the code is blank or does not follow the format
     */
    public TankCode {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("validation.tank-code.required");
        }
        if (!value.matches(PATTERN)) {
            throw new IllegalArgumentException("validation.tank-code.pattern");
        }
    }
}
