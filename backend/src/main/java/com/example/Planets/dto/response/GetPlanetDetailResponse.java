package com.example.Planets.dto.response;

import com.example.Planets.domain.PlanetDetail;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response object used to return planet details
 * after a successful search operation.
 */
public class GetPlanetDetailResponse {
    @JsonProperty
    private PlanetDetail planet;

    /**
     * Returns the planet detail contained in the response.
     *
     * @return the planet detail, or null if no matching
     *         planet was found
     */
    public PlanetDetail getPlanet() {
        return planet;
    }

    /**
     * Sets the planet detail in the response.
     *
     * @param planetDetail the planet detail to be returned
     */
    public void setPlanet(final PlanetDetail planetDetail) {
        this.planet = planetDetail;
    }
}
