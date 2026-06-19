package com.example.Planets.dto.response;

import com.example.Planets.domain.PlanetDetail;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.SortedSet;
import java.util.TreeSet;

/**
 * Response object used to return the planet
 * found during a search operation.
 */
public class GetPlanetsResponse {
    @JsonProperty
    private SortedSet<PlanetDetail> planets;

    /**
     * Creates a response object and initializes
     * the collection used to store planet details.
     */
    public GetPlanetsResponse() {
        planets = new TreeSet<>();
    }

    /**
     * Sets the planet to be returned in the response.
     *
     * @param planet the matching planet
     */
    public void addPlanet(final PlanetDetail planet) {
        planets.add(planet);
    }

    /**
     * Returns the planet contained in the response.
     *
     * @return the matching planet
     */
    public SortedSet<PlanetDetail> getPlanets() {
        return new TreeSet<>(planets);
    }
}
