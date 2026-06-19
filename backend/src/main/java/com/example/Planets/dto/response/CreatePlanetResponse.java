package com.example.Planets.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Response returned after successfully creating a planet.
 *
 * <p>This response contains a message describing the result of
 * the create planet operation. It is returned to the client after
 * a planet and its associated satellites have been successfully
 * persisted.</p>
 */
public class CreatePlanetResponse {

    @JsonProperty
    private String message;

    /**
     * Default constructor required for JSON serialization
     * and deserialization frameworks.
     */
    public CreatePlanetResponse() {
    }

    /**
     * Creates a response containing the supplied message.
     *
     * @param responseMessage message describing the outcome
     *                        of the create planet operation
     */
    public CreatePlanetResponse(final String responseMessage) {
        this.message = responseMessage;
    }

    /**
     * Returns the response message.
     *
     * @return message describing the result of the operation
     */
    public String getMessage() {
        return message;
    }
}