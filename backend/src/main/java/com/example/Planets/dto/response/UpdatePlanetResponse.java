package com.example.Planets.dto.response;
import com.example.Planets.domain.PlanetDetail;

/**
 * Response returned after updating an existing planet.
 *
 * <p>This DTO contains a confirmation message and the updated
 * state of the planet after the update operation has been applied.</p>
 */
public class UpdatePlanetResponse {
    private String message;
    private PlanetDetail planet;

    /**
     * Default constructor required for serialization/deserialization.
     */
    public UpdatePlanetResponse() {
    }

    /**
     * Creates a response containing the updated planet and a message.
     *
     * @param planet the updated planet details
     * @param message the result message (e.g. "Planet updated successfully")
     */
    public UpdatePlanetResponse(final PlanetDetail planet,
                                final String message) {
        this.message = message;
        this.planet = planet;
    }

    /**
     * Returns the result message of the update operation.
     *
     * @return update status message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Returns the updated planet details.
     *
     * @return updated planet information
     */
    public PlanetDetail getPlanet() {
        return planet;
    }
}
