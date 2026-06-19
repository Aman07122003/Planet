package com.example.Planets;

import com.example.Planets.dto.request.GetPlanetDetailRequest;
import com.example.Planets.dto.response.GetPlanetDetailResponse;
import com.example.Planets.dto.response.GetPlanetsResponse;
import com.example.Planets.repository.PlanetRepository;
import com.example.Planets.service.PlanetService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PlanetService class.
 * Verifies retrieval of all planets and
 * lookup of individual planets by number.
 */
public class PlanetServiceTest {

    /**
     * Repository used to provide planet data
     * for service testing.
     */
    private final PlanetRepository repository = new PlanetRepository();

    /**
     * Service instance under test.
     */
    private final PlanetService service = new PlanetService(repository);

    /**
     * Verifies that all planets can be retrieved
     * from the service.
     */
    @Test
    public void testGetAllPlanets() {

        GetPlanetsResponse response = service.getAllPlanets();

        assertNotNull(response);
        assertNotNull(response.getPlanets());
        assertEquals(8, response.getPlanets().size());
    }

    /**
     * Verifies that the service returns the correct
     * planet when a valid planet number is provided.
     */
    @Test
    public void testGetPlanetByNumberFound() {

        GetPlanetDetailRequest request = new GetPlanetDetailRequest(3);
        GetPlanetDetailResponse response = service.getPlanetByNumber(request);

        assertNotNull(response);
        assertNotNull(response.getPlanet());

        assertEquals("Earth", response.getPlanet().getName());
        assertEquals(3, response.getPlanet().getNumber());
    }

    /**
     * Verifies that the service returns an empty
     * response when the specified planet number
     * does not exist.
     */
    @Test
    public void testGetPlanetByNumberNotFound() {

        GetPlanetDetailRequest request = new GetPlanetDetailRequest(999);
        GetPlanetDetailResponse response = service.getPlanetByNumber(request);

        assertNotNull(response);
    }
}