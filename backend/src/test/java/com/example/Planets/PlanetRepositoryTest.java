package com.example.Planets;

import com.example.Planets.domain.Planet;
import com.example.Planets.repository.PlanetRepository;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.Iterator;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PlanetRepository class.
 * Verifies that planets can be retrieved individually
 * and as a collection, and that the repository returns
 * data in the expected insertion order.
 */
public class PlanetRepositoryTest {

    /**
     * Repository instance used for testing planet
     * retrieval operations.
     */
    private final PlanetRepository repository = new PlanetRepository();

    /**
     * Verifies that a planet can be successfully retrieved
     * when a valid planet number is provided. A random
     * valid planet number is selected from the range of
     * planets available in the repository.
     */
    @Test
    public void testGetPlanet() {

        Random random = new Random();

        int planetNumber = 1 + random.nextInt(8);

        Planet planet = repository.getPlanet(planetNumber);

        assertNotNull(planet);
        assertEquals(planetNumber, planet.getNumber());
    }

    /**
     * Verifies that the repository returns null when
     * a planet number is requested that does not exist
     * in the repository.
     */
    @Test
    public void testGetPlanetNotFound() {

        Planet planet = repository.getPlanet(999);

        assertNull(planet);
    }

    /**
     * Verifies that all planets stored in the repository
     * can be retrieved as a collection and that the
     * collection contains the expected number of planets.
     */
    @Test
    public void testGetPlanets() {

        Collection<Planet> planets = repository.getPlanets();
        assertNotNull(planets);
        assertEquals(8, planets.size());
    }

    /**
     * Verifies that planets are returned in the same
     * order in which they were inserted into the
     * repository. Since the repository uses a
     * LinkedHashMap, insertion order should be preserved.
     */
    @Test
    public void testGetPlanetsOrder() {

        Collection<Planet> planets =
                repository.getPlanets();

        Iterator<Planet> iterator = planets.iterator();

        assertEquals("Mercury", iterator.next().getName());
        assertEquals("Venus", iterator.next().getName());
        assertEquals("Earth", iterator.next().getName());
        assertEquals("Mars", iterator.next().getName());
        assertEquals("Jupiter", iterator.next().getName());
        assertEquals("Saturn", iterator.next().getName());
        assertEquals("Uranus", iterator.next().getName());
        assertEquals("Neptune", iterator.next().getName());
    }
}