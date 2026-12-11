package com.fueltrack.supply.platform.u20241d811;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Bootstrap class for the FuelTrack Supply Platform application.
 *
 * <p>Initializes Spring Boot auto-configuration and JPA auditing infrastructure.</p>
 */
@EnableJpaAuditing
@SpringBootApplication
public class FuelTrackSupplyPlatformApplication {
    public static void main(String[] args) {
        SpringApplication.run(FuelTrackSupplyPlatformApplication.class, args);
    }
}
