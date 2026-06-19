package com.example.Planets.repository;

import com.example.Planets.domain.Planet;
import com.example.Planets.domain.PlanetComposition;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

/**
 * Repository for managing {@link Planet} entities.
 *
 * <p>Extends:
 * <ul>
 *     <li>{@link JpaRepository} for standard CRUD operations.</li>
 *     <li>{@link JpaSpecificationExecutor} for dynamic, criteria-based queries.</li>
 * </ul>
 *
 * <p>Provides custom search functionality using Spring Data JPA Specifications.
 */
public interface PlanetRepository extends
        JpaRepository<Planet, Integer>,
        JpaSpecificationExecutor<Planet> {

    /**
     * Finds planets using optional search criteria.
     *
     * <p>SQL examples:
     *
     * <pre>
     * -- No filters
     * SELECT * FROM planet;
     *
     * -- Composition only
     * SELECT * FROM planet
     * WHERE planet_composition = 'ROCKY';
     *
     * -- Name only
     * SELECT * FROM planet
     * WHERE LOWER(name) LIKE '%ear%';
     *
     * -- Both filters
     * SELECT * FROM planet
     * WHERE planet_composition = 'ROCKY'
     *   AND LOWER(name) LIKE '%ear%';
     * </pre>
     *
     * @param searchText text to search in planet name (case-insensitive, partial match)
     * @param composition planet composition filter (nullable)
     * @return list of matching planets
     */
    default List<Planet> findAllByCriteria(
            String searchText,
            PlanetComposition composition) {

        Specification<Planet> spec = Specification
                .where(hasComposition(composition))
                .and(hasName(searchText));

        return findAll(spec);
    }

    /**
     * Specification: filter by planet composition.
     *
     * SQL equivalent:
     * WHERE planet_composition = ?
     */
    default Specification<Planet> hasComposition(PlanetComposition composition) {
        return (root, query, cb) ->
                composition == null
                        ? null
                        : cb.equal(root.get("planetComposition"), composition);
    }

    /**
     * Specification: filter by planet name (case-insensitive partial match).
     *
     * SQL equivalent:
     * WHERE LOWER(name) LIKE '%text%'
     */
    default Specification<Planet> hasName(String searchText) {
        return (root, query, cb) ->
                (searchText == null || searchText.isBlank())
                        ? null
                        : cb.like(
                        cb.lower(root.get("name")),
                        "%" + searchText.toLowerCase() + "%"
                );
    }
}