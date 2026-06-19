package com.example.Planets.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Request object used to capture satellite information
 * when creating a new planet.
 *
 * <p>Each instance represents a single satellite that will be
 * associated with the planet being created. The request contains
 * the satellite's name and its average distance from the planet.</p>
 */
public class CreateSatelliteRequest {

    @NotBlank
    private String name;

    @NotNull
    @Positive
    private Integer averageDistanceFromPlanet;

    /**
     * Default constructor required for JSON deserialization.
     */
    public CreateSatelliteRequest() {
    }

    /**
     * Returns the average distance of the satellite
     * from its parent planet.
     *
     * @return the average orbital distance in kilometers
     */
    public Integer getAverageDistanceFromPlanet() {
        return averageDistanceFromPlanet;
    }

    /**
     * Returns the satellite name.
     *
     * @return the name of the satellite
     */
    public String getName() {
        return name;
    }
}
