package com.example.Planets;


import com.example.Planets.domain.Planet;
import org.junit.jupiter.api.Test;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the Planet class.
 * Verifies planet name and number retrieval,
 * as well as object construction.
 */
public class PlanetTest {


    /**
     * Tests the getName method.
     */
    @Test
    public void testGetName() {

        String[] planetNames = {
                "Mercury",
                "Venus",
                "Earth",
                "Mars",
                "Jupiter",
                "Saturn",
                "Uranus",
                "Neptune"
        };

        Random random = new Random();

        int index = random.nextInt(planetNames.length);
        String expectedName = planetNames[index];

        Planet planet = new Planet(1, expectedName);
        assertEquals(expectedName, planet.getName());
    }

    /**
     * Tests the getNumber method.
     */
    @Test
    public void testGetNumber() {

        Random random = new Random();
        int expectedNumber = 1 + random.nextInt(8);

        Planet planet = new Planet(expectedNumber, "Mercury");
        assertEquals(expectedNumber, planet.getNumber());
    }

    /**
     * Tests the parameterized constructor.
     */
    @Test
    public void testParameterizedConstructor() {

        Planet[] planets = {
                new Planet(1, "Mercury"),
                new Planet(2, "Venus"),
                new Planet(3, "Earth"),
                new Planet(4, "Mars"),
                new Planet(5, "Jupiter"),
                new Planet(6, "Saturn"),
                new Planet(7, "Uranus"),
                new Planet(8, "Neptune")
        };

        Random random = new Random();

        int index = random.nextInt(planets.length);
        Planet expectedPlanet = planets[index];

        Planet actualPlanet = new Planet(expectedPlanet.getNumber(), expectedPlanet.getName());

        assertEquals(expectedPlanet.getName(), actualPlanet.getName());
        assertEquals(expectedPlanet.getNumber(), actualPlanet.getNumber());
    }
}