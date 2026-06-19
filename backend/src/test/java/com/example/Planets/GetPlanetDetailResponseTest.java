package com.example.Planets;

import com.example.Planets.domain.PlanetDetail;
import com.example.Planets.dto.response.GetPlanetDetailResponse;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Tests GetPlanetDetailResponse.
 */
public class GetPlanetDetailResponseTest {

    /**
     * Verifies that a new response contains no planet.
     */
    @Test
    public void testDefaultPlanetIsNull() {

        GetPlanetDetailResponse response =
                new GetPlanetDetailResponse();

        assertNull(response.getPlanet());
    }

    /**
     * Tests setPlanet and getPlanet.
     */
    @Test
    public void testSetPlanet() {

        Random random = new Random();

        int number = random.nextInt(100);

        PlanetDetail expectedPlanet =
                new PlanetDetail("TestPlanet", number);

        GetPlanetDetailResponse response =
                new GetPlanetDetailResponse();

        response.setPlanet(expectedPlanet);

        PlanetDetail actualPlanet =
                response.getPlanet();

        assertEquals(expectedPlanet.getName(),
                actualPlanet.getName());

        assertEquals(expectedPlanet.getNumber(),
                actualPlanet.getNumber());
    }
}