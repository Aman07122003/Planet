package com.example.Planets.service;

import jakarta.persistence.Column;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * Service responsible for analyzing entity classes
 * and extracting metadata about which fields are editable.
 *
 * <p>This is based on the JPA {@link Column#updatable()} attribute,
 * which defines whether a database column can be updated.
 *
 * <p>Uses Java Reflection to inspect entity fields at runtime.
 */
@Service
public class EditableFieldService {

    /**
     * Extracts a map of entity field names and their "editable" status.
     *
     * <p>Logic:
     * <ul>
     *     <li>Scan all declared fields in the entity class</li>
     *     <li>Check if the field has {@link Column} annotation</li>
     *     <li>Read {@code updatable()} property from the annotation</li>
     *     <li>Store field name → updatable flag in a map</li>
     * </ul>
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
     * @param entityClass JPA entity class to inspect
     * @return map of field names and whether they are updatable
     */
    public Map<String, Boolean> getEditableFields(final Class<?> entityClass) {

        // Stores field name → whether field is editable (updatable)
        Map<String, Boolean> editableFields = new HashMap<>();

        // Loop through all declared fields in the entity class
        for (Field field : entityClass.getDeclaredFields()) {

            /*
             * Get JPA @Column annotation if present.
             *
             * Example:
             * @Column(name = "planet_name", updatable = true)
             */
            Column column = field.getAnnotation(Column.class);

            // Only process fields that have @Column annotation
            if (column != null) {

                /*
                 * Store:
                 * key   → Java field name (e.g., "name")
                 * value → whether it is updatable in DB
                 */
                editableFields.put(
                        field.getName(),
                        column.updatable()
                );
            }
        }

        // Return final map of editable field metadata
        return editableFields;
    }
}