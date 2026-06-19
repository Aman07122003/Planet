//package com.example.Planets;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.http.ResponseEntity;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//public class PlanetControllerTest {
//
//    private final PlanetRepository repository =
//            new PlanetRepository();
//
//    private final PlanetService service =
//            new PlanetService(repository);
//
//    private final PlanetController controller =
//            new PlanetController(service);
//
//    /**
//     * Verifies retrieval of all planets.
//     */
//    @Test
//    public void testGetAllPlanets() {
//
//        ResponseEntity<GetPlanetsResponse> response =
//                controller.getAllPlanets();
//
//        assertEquals(200,
//                response.getStatusCode().value());
//
//        assertNotNull(response.getBody());
//
//        assertEquals(8,
//                response.getBody().getPlanets().size());
//    }
//
//    /**
//     * Verifies retrieval of a valid planet.
//     */
//    @Test
//    public void testGetPlanetByNumber() {
//
//        ResponseEntity<?> response =
//                controller.getPlanetByNumber(3);
//
//        assertEquals(200,
//                response.getStatusCode().value());
//
//        assertNotNull(response.getBody());
//
//        GetPlanetDetailResponse body =
//                (GetPlanetDetailResponse) response.getBody();
//
//        assertNotNull(body.getPlanet());
//
//        assertEquals("Earth",
//                body.getPlanet().getName());
//
//        assertEquals(3,
//                body.getPlanet().getNumber());
//    }
//
//    /**
//     * Verifies retrieval of a non-existent planet.
//     */
//    @Test
//    public void testGetPlanetByNumberNotFound() {
//
//        ResponseEntity<?> response =
//                controller.getPlanetByNumber(999);
//
//        assertEquals(200,
//                response.getStatusCode().value());
//
//        assertNotNull(response.getBody());
//
//        GetPlanetDetailResponse body =
//                (GetPlanetDetailResponse) response.getBody();
//
//        assertNull(body.getPlanet());
//    }
//}