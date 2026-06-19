package com.example.Planets;

import com.example.Planets.dto.request.GetPlanetDetailRequest;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests GetPlanetDetailRequest.
 */
public class GetPlanetDetailRequestTest {

    /**
     * Tests the constructor and getNumber method.
     */
    @Test
    public void testGetNumber() {

        Random random = new Random();

        int expectedNumber = random.nextInt(100);

        GetPlanetDetailRequest request = new GetPlanetDetailRequest(expectedNumber);
        assertEquals(expectedNumber, request.getNumber());
    }
}