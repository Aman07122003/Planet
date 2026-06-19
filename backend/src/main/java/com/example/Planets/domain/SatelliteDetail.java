package com.example.Planets.domain;

/**
 * Data Transfer Object (DTO) representing a simplified view of a Satellite.
 *
 * <p>This class is used to expose only the essential satellite information
 * such as its name and average orbital distance from its planet.
 * It is typically used in API responses instead of exposing
 * the full entity.</p>
 */
public class SatelliteDetail {

    private int averageDistanceFromPlanet;
    private String name;

    /**
     * Default constructor required for serialization frameworks.
     */
    public SatelliteDetail() {
    }

    /**
     * Creates a new SatelliteDetail DTO.
     *
     * <p>This constructor initializes the object with key satellite information
     * used for data transfer in service responses.</p>
     *
     * @param satelliteName name of the satellite
     * @param averageDistance average distance of the satellite
     *                        from its planet (in km)
     */
    public SatelliteDetail(final int averageDistance,
                           final String satelliteName) {

        this.averageDistanceFromPlanet = averageDistance;
        this.name = satelliteName;
    }

    /**
     * Returns the average orbital distance of the satellite from its planet.
     *
     * @return orbital distance in kilometers
     */
    public int getAverageDistanceFromPlanet() {
        return averageDistanceFromPlanet;
    }

    /**
     * Returns the name of the satellite.
     *
     * @return satellite name
     */
    public String getName() {
        return name;
    }
}
