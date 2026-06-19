package com.example.Planets.bootstrap;

import com.example.Planets.domain.Planet;
import com.example.Planets.domain.PlanetComposition;
import com.example.Planets.domain.Satellite;
import com.example.Planets.repository.PlanetRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Populates the application's data store with an initial set of
 * {@link Planet} aggregates when the Spring Boot application starts.
 *
 * <p>This class is registered as a Spring-managed component through the
 * {@link Component} annotation. Because it implements
 * {@link CommandLineRunner}, Spring automatically invokes the
 * {@link #run(String...)} method after the application context has been
 * fully initialized.</p>
 *
 * <p>The inserted records represent the planets of the Solar System
 * together with a sample set of natural satellites. The data provides
 * a predefined dataset that can be used for development, testing,
 * demonstrations, or learning purposes.</p>
 */
@Component
@Order(0)
public class PlanetPopulator implements CommandLineRunner {
    private final PlanetRepository repository;

    /**
     * Creates a new {@code PlanetPopulator}.
     *
     * <p>Spring injects an instance of {@link PlanetRepository} using
     * constructor-based dependency injection.</p>
     *
     * @param planetRepository repository used to store planet data
     */
    public PlanetPopulator(
            final PlanetRepository planetRepository) {
        this.repository = planetRepository;
    }

    /**
     * Executes automatically during application startup and inserts
     * a predefined collection of planets and satellites into the database.
     *
     * <p>Each planet is created as an aggregate root and any associated
     * satellites are added through the planet's domain behavior before
     * the aggregate is persisted.</p>
     *
     * <p>The {@code saveAll()} method is used to persist all planet
     * aggregates in a single repository operation rather than issuing
     * multiple individual {@code save()} calls.</p>
     *
     * <p>The following planets are inserted:</p>
     * <ul>
     *     <li>Mercury</li>
     *     <li>Venus</li>
     *     <li>Earth</li>
     *     <li>Mars</li>
     *     <li>Jupiter</li>
     *     <li>Saturn</li>
     *     <li>Uranus</li>
     *     <li>Neptune</li>
     * </ul>
     *
     * <p>Associated satellites are also created and linked to their
     * parent planets. Because {@link Planet} is the aggregate root,
     * satellites are persisted automatically through cascading
     * persistence when the planets are saved.</p>
     *
     * @param args command-line arguments passed to the application
     */
    @Override
    public void run(final String... args) {

        Planet mercury = new Planet(1, "Mercury", PlanetComposition.SOLID, 58);

        Planet venus = new Planet(2, "Venus", PlanetComposition.SOLID, 108);

        Planet earth = new Planet(3, "Earth", PlanetComposition.SOLID, 150);
        earth.addSatellite(new Satellite("Moon", 384400));

        Planet mars = new Planet(4, "Mars", PlanetComposition.SOLID, 228);
        mars.addSatellite(new Satellite("Phobos", 9376));
        mars.addSatellite(new Satellite("Deimos", 23463));

        Planet jupiter = new Planet(5, "Jupiter", PlanetComposition.GAS, 779);
        jupiter.addSatellite(new Satellite("Io", 421700));
        jupiter.addSatellite(new Satellite("Europa", 671100));
        jupiter.addSatellite(new Satellite("Ganymede",1070400));
        jupiter.addSatellite(new Satellite("Callisto", 1882700));

        Planet saturn = new Planet(6, "Saturn", PlanetComposition.GAS, 1434);
        saturn.addSatellite(new Satellite("Titan", 1221870));
        saturn.addSatellite(new Satellite("Enceladus", 238000));
        saturn.addSatellite(new Satellite("Mimas", 185540));

        Planet uranus = new Planet(7, "Uranus", PlanetComposition.GAS, 2871);
        uranus.addSatellite(new Satellite("Titania", 436300));
        uranus.addSatellite(new Satellite("Oberon", 583500));

        Planet neptune = new Planet(8, "Neptune", PlanetComposition.GAS, 4495);
        neptune.addSatellite(new Satellite("Triton", 354759));
        neptune.addSatellite(new Satellite("Nereid", 5513818));

        repository.saveAll(List.of(
                mercury,
                venus,
                earth,
                mars,
                jupiter,
                saturn,
                uranus,
                neptune
        ));
    }
}
