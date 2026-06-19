package com.example.Planets.domain;

import java.util.Map;
import java.util.Set;

/**
 * Represents detailed information about a planet.
 * <p>
 * This class is an immutable data transfer object containing a planet's
 * identifying information, composition, average distance from its star,
 * and number of natural satellites.
 * </p>
 */
public class PlanetDetail implements Comparable<PlanetDetail> {


    private final int averageDistanceFromStar;
    private final String name;
    private final int number;
    private final PlanetComposition planetComposition;
    private final int satelliteCount;
    private final Set<SatelliteDetail> satellites;
    private final Map<String, Boolean> editableFields;

    /**
     * Creates a planet detail object with the specified properties.
     *
     * @param planetName the name of the planet
     * @param planetNumber the ordinal number of the planet
     * @param planetComp the composition classification of the planet
     * @param planetAverageDistanceFromStar the average distance from
     *                                      the planet to its star
     * @param planetSatelliteCount the number of natural satellites
     *                             orbiting the planet
     */
    public PlanetDetail(
            final String planetName,
            final int planetNumber,
            final PlanetComposition planetComp,
            final int planetAverageDistanceFromStar,
            final int planetSatelliteCount,
            final Set<SatelliteDetail> planetSatellites,
            final Map<String, Boolean> planetEditableFields) {

        this.averageDistanceFromStar =
                planetAverageDistanceFromStar;

        this.name = planetName;
        this.number = planetNumber;
        this.planetComposition = planetComp;
        this.satelliteCount = planetSatelliteCount;
        this.satellites = planetSatellites;

        this.editableFields = planetEditableFields;
    }

    /**
     * Compares this planet detail with another planet detail
     * based on their planet numbers.
     *
     * @param other the planet detail to compare with
     * @return a negative integer, zero, or a positive integer as this
     *         planet's number is less than, equal to, or greater than
     *         the specified planet's number
     */
    public int compareTo(final PlanetDetail other) {
        return Integer.compare(this.number, other.number);
    }

    /**
     * Returns the average distance of the planet from its star.
     *
     * @return the average distance from the star
     */
    public int getAverageDistanceFromStar() {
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

    public Map<String, Boolean> getEditableFields() {
        return editableFields;
    }

    /**
     * Returns the ordinal number of the planet.
     *
     * @return the planet number
     */
    public int getNumber() {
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
     * Returns the number of natural satellites orbiting the planet.
     *
     * @return the satellite count
     */
    public int getSatelliteCount() {
        return satelliteCount;
    }

    /**
     * Returns all natural satellites orbiting this planet.
     *
     * @return the set of satellites associated with this planet
     */
    public Set<SatelliteDetail> getSatellites() {
        return satellites;
    }
}
