package com.example.Planets.controller;
import com.example.Planets.domain.PlanetComposition;
import com.example.Planets.dto.request.CreatePlanetRequest;
import com.example.Planets.dto.request.GetPlanetDetailRequest;
import com.example.Planets.dto.request.GetPlanetsRequest;
import com.example.Planets.dto.request.UpdatePlanetRequest;
import com.example.Planets.dto.response.CreatePlanetResponse;
import com.example.Planets.dto.response.GetPlanetDetailResponse;
import com.example.Planets.dto.response.GetPlanetsResponse;
import com.example.Planets.dto.response.UpdatePlanetResponse;
import com.example.Planets.service.PlanetService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller that exposes endpoints for managing planets.
 *
 * <p>Provides operations to create, retrieve, filter, and update planets.
 * Acts as the entry point between the frontend (Angular)
 * and backend service layer.</p>
 */
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/planets")
@RestController
public class PlanetController {

    private final PlanetService service;

    /**
     * Creates a new controller with the injected service dependency.
     *
     * @param planetService service used to perform all
     *                      planet-related operations
     */
    public PlanetController(final PlanetService planetService) {
        this.service = planetService;
    }

    /**
     * Creates a new planet and saves it to the database.
     *
     * <p>The request contains all required planet data
     * including optional satellites.
     * Validation is applied before processing.</p>
     *
     * @param request request body containing planet details
     * @return response indicating creation status
     */
    @PutMapping
    public ResponseEntity<CreatePlanetResponse> createPlanet(
            @Valid
            @RequestBody
            final CreatePlanetRequest request) {

        CreatePlanetResponse response = service.createPlanet(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves a planet by its unique planet number.
     *
     * <p>If the planet does not exist, a 404 response is returned.</p>
     *
     * @param number unique planet identifier
     * @return planet details or 404 if not found
     */
    @GetMapping("/{number}")
    public ResponseEntity<?> getPlanetByNumber(@PathVariable final int number) {

        GetPlanetDetailRequest request = new GetPlanetDetailRequest(number);
        GetPlanetDetailResponse response = service.getPlanetByNumber(request);

        if (response.getPlanet() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(response);
    }

    /**
     * Retrieves all planets or filters them by composition type.
     *
     * @param composition optional filter for planet composition
     *                    (SOLID, GAS, etc.)
     * @return list of matching planets
     */
    @GetMapping
    public ResponseEntity<GetPlanetsResponse> getPlanets(
            @RequestParam(required = false) String searchText,
            @RequestParam(required = false) PlanetComposition composition) {

        GetPlanetsRequest request = new GetPlanetsRequest(searchText, composition);
        GetPlanetsResponse response = service.getPlanets(request);

        return ResponseEntity.ok(response);
    }

    /**
     * Updates an existing planet by its number.
     *
     * <p>This endpoint modifies planet properties such as name,
     * composition, distance from star, and satellites (if provided).
     * The updated planet is persisted and returned in the response.</p>
     *
     * @param number planet identifier to update
     * @param request request body containing updated planet data
     * @return updated planet response with confirmation message
     */
    @PostMapping("/{number}")
    public ResponseEntity<UpdatePlanetResponse> updatePlanet(
            @PathVariable final int number,
            @RequestBody final UpdatePlanetRequest request) {

        UpdatePlanetResponse response = service.updatePlanet(number, request);

        return ResponseEntity.ok(response);
    }
}
