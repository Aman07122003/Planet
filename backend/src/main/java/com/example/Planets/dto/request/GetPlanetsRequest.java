package com.example.Planets.dto.request;

import com.example.Planets.domain.PlanetComposition;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Request object used to specify criteria for retrieving planets.
 *
 * <p>This supports filtering planets using:</p>
 * <ul>
 *     <li>Planet composition (e.g., SOLID, GAS)</li>
 *     <li>Search text for planet name (partial match)</li>
 * </ul>
 *
 * <p>If no filters are provided, all planets are returned.</p>
 */
public class GetPlanetsRequest {

    /**
     * Filter by planet composition (SOLID, GAS, etc.).
     */
    @JsonProperty
    private PlanetComposition planetComposition;

    /**
     * Text used to search planet names (case-insensitive, partial match).
     */
    @JsonProperty
    private String searchText;

    /**
     * Default constructor required for JSON deserialization.
     */
    public GetPlanetsRequest() {
    }

    /**
     * Constructor for composition-only filtering.
     *
     * @param planetComposition the planet composition filter
     */
    public GetPlanetsRequest(final PlanetComposition planetComposition) {
        this.planetComposition = planetComposition;
    }

    /**
     * Constructor for full filtering (search + composition).
     *
     * @param searchText        text to search in planet name
     * @param planetComposition  planet composition filter
     */
    public GetPlanetsRequest(final String searchText,
                             final PlanetComposition planetComposition) {
        this.searchText = searchText;
        this.planetComposition = planetComposition;
    }

    /**
     * Returns the planet composition filter.
     *
     * @return planet composition or null if not applied
     */
    public PlanetComposition getPlanetComposition() {
        return planetComposition;
    }

    /**
     * Returns the search text used for planet name filtering.
     *
     * @return search text or null if not applied
     */
    public String getSearchText() {
        return searchText;
    }
}