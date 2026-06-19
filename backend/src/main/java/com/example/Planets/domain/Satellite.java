package com.example.Planets.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.NaturalId;

/**
 * Entity representing a natural satellite orbiting a planet.
 *
 * <p>This class is mapped to the "satellite" table and contains
 * metadata about a satellite including its name, orbital distance,
 * and associated planet.</p>
 */
@Entity
@Table(name = "satellite")
public class Satellite {

    @Column(name = "average_distance_from_planet",
            nullable = false, updatable = false)
    @Positive(message = "Average distance from planet must be greater than 0")
    private int averageDistanceFromPlanet;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "satellite_name", length = 20,
            nullable = false, unique = true)
    @Size(min = 1, max = 20, message = "Satellite name must contain "
            + "between {min} and {max} characters")
    @NotBlank(message = "Satellite name cannot be blank")
    @NaturalId
    private String name;

    @ManyToOne(optional = false)
    @JoinColumn(name = "planet", nullable = false)
    @NotNull(message = "planet reference can not be null")
    private Planet planet;

    /**
     * Default constructor required by JPA.
     */
    public Satellite() {
    }

    /**
     * Creates a new Satellite instance.
     *
     * <p>All fields are required and represent immutable core properties
     * of the satellite once persisted.</p>
     *
     * @param satelliteName name of the satellite (must be unique)
     * @param avgDistance average orbital distance from its planet
     */
    public Satellite(final String satelliteName,
                     final int avgDistance) {
        this.averageDistanceFromPlanet = avgDistance;
        this.name = satelliteName;
    }

    /**
     * Returns the average orbital distance between this
     * satellite and its planet.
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

    /**
     * Returns the planet that this satellite orbits.
     *
     * @return parent planet entity
     */
    public Planet getPlanet() {
        return planet;
    }

    void setPlanet(final Planet satellitePlanet) {
        this.planet = satellitePlanet;
    }
}
