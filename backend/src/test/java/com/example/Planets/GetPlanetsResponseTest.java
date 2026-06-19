package com.example.Planets;

import com.example.Planets.domain.PlanetDetail;
import com.example.Planets.dto.response.GetPlanetsResponse;
import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.SortedSet;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test the class GetPlanetsResponse.
 */
public class GetPlanetsResponseTest {

    /**
     * Instances of all PlanetDetail objects.
     */
    private static final PlanetDetail[] PLANETS = {
            new PlanetDetail("Mercury", 1),
            new PlanetDetail("Venus", 2),
            new PlanetDetail("Earth", 3),
            new PlanetDetail("Mars", 4),
            new PlanetDetail("Jupiter", 5),
            new PlanetDetail("Saturn", 6),
            new PlanetDetail("Uranus", 7),
            new PlanetDetail("Neptune", 8)
    };

    /**
     * Tests addPlanet.
     */
    @Test
    public void testAddPlanet() {

        Random random = new Random(12345);

        int index = random.nextInt(PLANETS.length);
        PlanetDetail expectedPlanet = PLANETS[index];

        GetPlanetsResponse response = new GetPlanetsResponse();

        response.addPlanet(expectedPlanet);

        SortedSet<PlanetDetail> planets = response.getPlanets();

        assertEquals(1, planets.size());

        PlanetDetail actualPlanet = planets.first();
        assertEquals(expectedPlanet.getName(), actualPlanet.getName());
        assertEquals(expectedPlanet.getNumber(), actualPlanet.getNumber());
    }

    /**
     * Tests getPlanets.
     */
    @Test
    public void testGetPlanets() {

        Random random = new Random(54321);

        int index = random.nextInt(PLANETS.length);
        PlanetDetail expectedPlanet = PLANETS[index];

        GetPlanetsResponse response = new GetPlanetsResponse();

        response.addPlanet(expectedPlanet);

        SortedSet<PlanetDetail> planets = response.getPlanets();
        assertEquals(1, planets.size());

        PlanetDetail actualPlanet = planets.first();

        assertEquals(expectedPlanet.getName(), actualPlanet.getName());
        assertEquals(expectedPlanet.getNumber(), actualPlanet.getNumber());
    }
}