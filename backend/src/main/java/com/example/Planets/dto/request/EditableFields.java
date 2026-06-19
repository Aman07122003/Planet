package com.example.Planets.dto.request;

import java.util.HashMap;
import java.util.Map;

/**
 * DTO representing a map of entity fields and their editability status.
 *
 * <p>This class is used to expose which fields of an entity are
 * editable (true) or non-editable (false), typically based on
 * JPA metadata such as {@code @Column(updatable = false)}.
 *
 * <p>Example output:
 * <pre>
 * {
 *   "name" = true,
 *   "id" = false,
 *   "createdAt" = false
 * }
 * </pre>
 *
 * <p>This is a mutable DTO where fields are added dynamically.
 */
public class EditableFields {

    /**
     * Stores field name → editable flag mapping.
     *
     * <p>Key   = entity field name
     * <p>Value = true (editable) / false (not editable)
     */
    private final Map<String, Boolean> fields = new HashMap<>();

    /**
     * Returns the map of fields and their editability status.
     *
     * <p>Note: The returned map is live and mutable.
     * Changes to it will affect the internal state of this DTO.
     *
     * @return map of field names and editability flags
     */
    public Map<String, Boolean> getFields() {
        return fields;
    }

    /**
     * Adds or updates a field's editability status.
     *
     * <p>If the field already exists, its value will be overwritten.
     *
     * @param fieldName name of the entity field (e.g. "name", "id")
     * @param editable true if field is editable, false otherwise
     */
    public void setField(
            final String fieldName,
            final boolean editable) {

        fields.put(fieldName, editable);
    }
}