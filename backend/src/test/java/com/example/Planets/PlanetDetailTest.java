package com.example.Planets;

import com.example.Planets.domain.PlanetComposition;
import com.example.Planets.domain.PlanetDetail;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for the PlanetDetail class.
 */
public class PlanetDetailTest {

    /**
     * Verifies that the getName method returns the expected name.
     */
    @Test
    public void testGetName() {

        String expectedName = "Planet" + new Random().nextInt(1000);

        PlanetDetail planet = new PlanetDetail(
                expectedName,
                1,
                PlanetComposition.SOLID,
                100,
                1);

        assertEquals(expectedName, planet.getName());
    }

    /**
     * Verifies that the getNumber method returns the expected number.
     */
    @Test
    public void testGetNumber() {

        int expectedNumber = new Random().nextInt(1000) + 1;

        PlanetDetail planet = new PlanetDetail(
                "Earth",
                expectedNumber,
                PlanetComposition.SOLID,
                100,
                1);

        assertEquals(expectedNumber, planet.getNumber());
    }

    /**
     * Verifies that the getPlanetComposition method returns
     * the expected composition.
     */
    @Test
    public void testGetPlanetComposition() {

        PlanetComposition[] compositions =
                PlanetComposition.values();

        PlanetComposition expectedComposition =
                compositions[new Random().nextInt(compositions.length)];

        PlanetDetail planet = new PlanetDetail(
                "Earth",
                3,
                expectedComposition,
                100,
                1);

        assertEquals(expectedComposition,
                planet.getPlanetComposition());
    }

    /**
     * Verifies that the getAverageDistanceFromStar method
     * returns the expected distance.
     */
    @Test
    public void testGetAverageDistanceFromStar() {

        int expectedDistance = new Random().nextInt(1_000_000);

        PlanetDetail planet = new PlanetDetail(
                "Earth",
                3,
                PlanetComposition.SOLID,
                expectedDistance,
                1);

        assertEquals(expectedDistance,
                planet.getAverageDistanceFromStar());
    }

    /**
     * Verifies that the getSatelliteCount method returns
     * the expected satellite count.
     */
    @Test
    public void testGetSatelliteCount() {

        int expectedSatelliteCount = new Random().nextInt(100);

        PlanetDetail planet = new PlanetDetail(
                "Earth",
                3,
                PlanetComposition.SOLID,
                100,
                expectedSatelliteCount);

        assertEquals(expectedSatelliteCount,
                planet.getSatelliteCount());
    }
}