package com.example.Planets.dto.request;

import com.example.Planets.domain.PlanetComposition;
import jakarta.validation.Valid;

import java.util.Set;

/**
 * Request object used to provide the information required
 * to create a new planet.
 *
 * <p>The request contains the planet's identifying properties,
 * composition, average distance from its star, and any
 * associated satellites that should be created as part of
 * the same aggregate.</p>
 */
public class CreatePlanetRequest {

    private Integer averageDistanceFromStar;
    private String name;
    private Integer number;
    private PlanetComposition planetComposition;
    @Valid
    private Set<CreateSatelliteRequest> satellites;

    /**
     * Default constructor required for request deserialization.
     */
    public CreatePlanetRequest() {
    }

    /**
     * Returns the average distance of the planet from its star.
     *
     * @return the average distance from the star
     */
    public Integer getAverageDistanceFromStar() {
        return averageDistanceFromStar;
    }

    /**
     * Returns the name of the planet.
     *
     * @return the planet name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the number assigned to the planet.
     *
     * @return the planet number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * Returns the composition classification of the planet.
     *
     * @return the planet composition
     */
    public PlanetComposition getPlanetComposition() {
        return planetComposition;
    }

    /**
     * Returns the satellites that should be created and
     * associated with the planet.
     *
     * @return the set of satellite creation requests
     */
    public Set<CreateSatelliteRequest> getSatellites() {
        return satellites;
    }
}
