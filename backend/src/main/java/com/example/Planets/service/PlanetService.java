package com.example.Planets.service;

import com.example.Planets.domain.Planet;
import com.example.Planets.domain.PlanetDetail;
import com.example.Planets.domain.Satellite;
import com.example.Planets.domain.SatelliteDetail;
import com.example.Planets.dto.request.*;
import com.example.Planets.dto.response.CreatePlanetResponse;
import com.example.Planets.dto.response.GetPlanetDetailResponse;
import com.example.Planets.dto.response.GetPlanetsResponse;
import com.example.Planets.dto.response.UpdatePlanetResponse;
import com.example.Planets.repository.PlanetRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.Optional;
import java.util.HashSet;
import java.util.Set;

/**
 * Handles operations related to planets.
 *
 * <p>This class gets planet information from the repository
 * and prepares it to be returned to the caller.</p>
 */
@Service
public class PlanetService {
    private final PlanetRepository repository;
    private final EditableFieldService editableFieldService;

    /**
     * Converts a {@link Planet} entity into a {@link PlanetDetail} DTO.
     *
     * <p>This includes mapping all associated satellites into their
     * corresponding DTO representations.</p>
     *
     * @param planet the planet entity to convert
     * @return a detailed DTO representing the planet
     */
    private PlanetDetail toPlanetDetail(final Planet planet) {

        Set<SatelliteDetail> satellites = new HashSet<>();

        for (Satellite satellite : planet.getSatellites()) {
            satellites.add(toSatelliteDetail(satellite));
        }

        Map<String, Boolean> editableFields =
                editableFieldService.getEditableFields(
                        Planet.class);

        editableFields.put("satellites", true);

        return new PlanetDetail(
                planet.getName(),
                planet.getNumber(),
                planet.getPlanetComposition(),
                planet.getAverageDistanceFromStar(),
                planet.getSatellites().size(),
                satellites,
                editableFields
        );
    }
    /**
     * Converts a {@link Satellite} entity into a {@link SatelliteDetail} DTO.
     *
     * @param satellite the satellite entity to convert
     * @return a DTO representing the satellite
     */
    private SatelliteDetail toSatelliteDetail(final Satellite satellite) {

        return new SatelliteDetail(
                satellite.getAverageDistanceFromPlanet(),
                satellite.getName());
    }

    /**
     * Creates a new instance of {@link PlanetService}.
     *
     * @param planetRepository repository used to access planet data
     */
    public PlanetService(final PlanetRepository planetRepository, final EditableFieldService editableFieldService) {
        this.repository = planetRepository;
        this.editableFieldService = editableFieldService;
    }
    /**
     * Creates a new planet and persists it along with any
     * associated satellites.
     *
     * <p>The incoming request is converted into a
     * {@link Planet} aggregate. Any satellites included in
     * the request are added to the planet before the entire
     * aggregate is saved.</p>
     *
     * @param request request containing the planet and
     *                satellite information
     * @return response indicating the planet was created
     *         successfully
     */
    @Transactional
    public CreatePlanetResponse createPlanet(final CreatePlanetRequest request) {

        if (repository.existsById(request.getNumber())) {
            throw new RuntimeException("Planet number already exists");
        }

        Planet planet = new Planet(
                request.getNumber(),
                request.getName(),
                request.getPlanetComposition(),
                request.getAverageDistanceFromStar()
        );

        if (request.getSatellites() != null) {

            for (CreateSatelliteRequest satelliteRequest : request.getSatellites()) {

                Satellite satellite = new Satellite(
                        satelliteRequest.getName(),
                        satelliteRequest.getAverageDistanceFromPlanet()
                );

                planet.addSatellite(satellite);
            }
        }

        repository.save(planet);

       return new CreatePlanetResponse("Planet created successfully");
    }
    /**
     * Retrieves a planet by its unique planet number.
     *
     * <p>If a planet with the given number exists, it is converted into
     * a detailed response object. Otherwise, an empty response is returned.</p>
     *
     * @param request request containing the planet number to search for
     * @return response containing planet details, or empty if not found
     */
    @NonNull
    public GetPlanetDetailResponse getPlanetByNumber(
            @NonNull final GetPlanetDetailRequest request) {

        final GetPlanetDetailResponse response =
                new GetPlanetDetailResponse();

        Optional<Planet> planet =
                repository.findById(request.getNumber());

        if (planet.isEmpty()) {
            return response;
        }

        Planet entity = planet.get();
        response.setPlanet(toPlanetDetail(entity));

        return response;
    }

    /**
     * Retrieves all planets matching the specified composition filter.
     *
     * <p>If no composition is provided, all planets are returned.</p>
     *
     * @param request request containing optional planet composition filter
     * @return response containing matching planets
     */
    @NonNull
    public GetPlanetsResponse getPlanets(
            @NonNull final GetPlanetsRequest request) {

        final GetPlanetsResponse response = new GetPlanetsResponse();

        Iterable<Planet> planets = repository.findAllByCriteria(
                request.getSearchText(),
                request.getPlanetComposition()
        );

        for (Planet planet : planets) {
            response.addPlanet(toPlanetDetail(planet));
        }

        return response;
    }

    /**
     * Updates an existing planet with the provided details.
     *
     * <p>This method retrieves the planet by its unique number,
     * applies the updated fields from the request, and persists
     * the changes to the database.</p>
     *
     * <p>Only mutable fields such as name, composition, and
     * average distance from the star are updated. Immutable fields
     * like the planet number are not modified.</p>
     *
     * @param number the unique identifier of the planet to update
     * @param request the request object containing updated planet details
     * @return a response containing the updated planet
     * information and status message
     */
    @Transactional
    public UpdatePlanetResponse updatePlanet(
            final int number,
            final UpdatePlanetRequest request) {

        Planet planet = repository.findById(number)
                .orElseThrow(() -> new RuntimeException("Planet not found"));

        planet.setName(request.getName());
        planet.setPlanetComposition(request.getPlanetComposition());
        planet.setAverageDistanceFromStar(request.getAverageDistanceFromStar());

        Planet saved = repository.save(planet);

        return new UpdatePlanetResponse(toPlanetDetail(saved),
                "Planet updated successfully");
    }


}
