package com.fueltrack.supply.platform.u20241d811.supply.domain.model.valueobjects;

/**
 * status of a fuel allocation, a new allocation always starts as pending
 *
 * @author Rodrigo Andree Saavedra Flores
 */
public enum AllocationStatus {
    PENDING,
    COMPLETED,
    CANCELLED,
    REJECTED
}
