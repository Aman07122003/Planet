package com.example.Planets.dto.request;

import com.example.Planets.domain.PlanetComposition;
import jakarta.validation.Valid;

import java.util.Set;

/**
 * Request object used to update an existing planet.
 *
 * <p>This DTO carries optional update fields for a planet,
 * including its name, composition, average distance from its star,
 * and associated satellites.</p>
 *
 * <p>Only provided fields will typically be applied during update
 * depending on service-layer logic (full or partial update).</p>
 */
public class UpdatePlanetRequest {

    private Integer number;
    private String name;
    private PlanetComposition planetComposition;
    private Integer averageDistanceFromStar;

    @Valid
    private Set<CreateSatelliteRequest> satellites;

    /**
     * Default constructor required for request deserialization.
     */
    public UpdatePlanetRequest() {
    }

    /**
     * Returns the updated average distance of the planet
     * from its star.
     *
     * @return average distance from star
     */
    public Integer getAverageDistanceFromStar() {
        return averageDistanceFromStar;
    }

    /**
     * Returns the updated name of the planet.
     *
     * @return the planet name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the planet number.
     *
     * <p>This identifies which planet is being updated.</p>
     *
     * @return the planet number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * Returns the updated composition type of the planet.
     *
     * @return the planet composition
     */
    public PlanetComposition getPlanetComposition() {
        return planetComposition;
    }

    /**
     * Returns the updated set of satellites for the planet.
     *
     * <p>If provided, this may replace or modify the existing
     * satellites depending on service-layer implementation.</p>
     *
     * @return set of satellite update/create requests
     */
    public Set<CreateSatelliteRequest> getSatellites() {
        return satellites;
    }
}