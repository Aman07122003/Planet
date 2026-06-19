package com.example.Planets.domain;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.NaturalId;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a planet in a planetary system.
 *
 * <p>This entity is persisted in the database and stores core information
 * about a planet including its identity, physical
 * properties, and satellites.</p>
 *
 * <p>A planet has a unique number (primary key), a unique name (natural ID),
 * a composition type, an average distance from its star, and a collection
 * of natural satellites.</p>
 */
@Entity
@Table(name = "planet")
public class Planet {

    @Column(name = "average_distance_from_star",
            nullable = false)
    @Positive(message = "Average distance from star must be greater than 0")
    private int averageDistanceFromStar;

    @Column(name = "planet_name", length = 20, nullable = false, unique = true, updatable = false)
    @Size(min = 1, max = 20, message = "Planet name must contain between {min} and {max} characters")
    @NotBlank(message = "Planet name cannot be blank")
    @NaturalId
    private String name;

    @Column(name = "planet_number", nullable = false, updatable = false)
    @Min(value = 1, message = "Planet number cannot be less than 1")
    @NotNull(message = "Planet number is required")
    @Id
    private Integer number;

    @Column(name = "planet_composition", nullable = false, updatable = false)
    @NotNull(message = "Planet composition is required")
    @Enumerated(EnumType.STRING)
    private PlanetComposition planetComposition;

    @OneToMany(mappedBy = "planet",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    @Valid
    private Set<Satellite> satellites = new HashSet<>();

    /**
     * Default constructor required by JPA.
     */
    public Planet() {
    }

    /**
     * Creates a planet with the specified properties.
     *
     * @param planetNumber unique planet identifier
     * @param planetName name of the planet
     * @param composition composition type of the planet
     * @param avgDistanceFromStar distance from the star
     */
    public Planet(final int planetNumber,
                  final String planetName,
                  final PlanetComposition composition,
                  final int avgDistanceFromStar) {

        this.averageDistanceFromStar = avgDistanceFromStar;
        this.name = planetName;
        this.number = planetNumber;
        this.planetComposition = composition;
    }

    /**
     * Adds a satellite to this planet and sets the bidirectional relationship.
     *
     * @param satellite satellite to be added
     */
    public void addSatellite(final Satellite satellite) {
        satellites.add(satellite);
        satellite.setPlanet(this);
    }

    /**
     * Returns the average distance of the planet from its star.
     *
     * @return average distance from star
     */
    public int getAverageDistanceFromStar() {
        return averageDistanceFromStar;
    }

    /**
     * Returns the name of the planet.
     *
     * @return planet name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the planet's unique number.
     *
     * @return planet number
     */
    public Integer getNumber() {
        return number;
    }

    /**
     * Returns the composition type of the planet.
     *
     * @return planet composition
     */
    public PlanetComposition getPlanetComposition() {
        return planetComposition;
    }

    /**
     * Returns the number of satellites orbiting the planet.
     *
     * @return satellite count
     */
    public int getSatelliteCount() {
        return satellites.size();
    }

    /**
     * Returns all satellites belonging to this planet.
     *
     * @return set of satellites
     */
    public Set<Satellite> getSatellites() {
        return satellites;
    }

    /**
     * Updates the average distance from the star.
     *
     * @param averageDistance new distance value
     */
    public void setAverageDistanceFromStar(final int averageDistance) {
        this.averageDistanceFromStar = averageDistance;
    }

    /**
     * Updates the planet name.
     *
     * @param planetName new planet name
     */
    public void setName(final String planetName) {
        this.name = planetName;
    }

    /**
     * Updates the planet composition type.
     *
     * @param composition new composition value
     */
    public void setPlanetComposition(final PlanetComposition composition) {
        this.planetComposition = composition;
    }
}
