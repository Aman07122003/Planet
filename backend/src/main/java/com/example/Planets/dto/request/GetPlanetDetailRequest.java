package com.example.Planets.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request object used to provide planet details
 * when adding a new planet.
 */
public class GetPlanetDetailRequest {
    @JsonProperty
    private int number;

    /**
     * Creates a request object containing the details
     * of a planet to be added.
     *
     * @param num the number assigned to the planet
     */
    public GetPlanetDetailRequest(final int num) {
        this.number = num;
    }

    /**
     * Returns the number of the planet.
     *
     * @return the planet number
     */
    public int getNumber() {
        return number;
    }
}
