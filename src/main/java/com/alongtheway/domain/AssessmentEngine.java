package com.alongtheway.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.alongtheway.domain.assessment.Archetype;
import com.alongtheway.domain.assessment.ObservationDefinition;
import com.alongtheway.domain.assessment.ObservationRecord;

public class AssessmentEngine {

    private final List<Archetype> archetypes;
    private final Map<String, Map<String, List<ObservationDefinition>>> definitions;
    private final List<ObservationRecord> records = new ArrayList<>();

    /**
     * Creates the assessment engine.
     *
     * @param archetypes  the archetypes a player can match
     * @param definitions the observation definitions of each location, by action
     */
    public AssessmentEngine(
        List<Archetype> archetypes,
        Map<String, Map<String, List<ObservationDefinition>>> definitions
    ) {
        this.archetypes = List.copyOf(archetypes);
        this.definitions = definitions;
    }

    /**
     * Returns the archetypes a player can match.
     *
     * @return a list of archetypes
     */
    public List<Archetype> getArchetypes() {
        return archetypes;
    }

    /**
     * Returns the observation records.
     *
     * @return the records
     */
    public List<ObservationRecord> getRecords() {
        return List.copyOf(records);
    }

    /**
     * Checks if a location has any recorded action.
     *
     * @param locationId the location to check
     * @return true if the location has a record
     */
    public boolean hasRecord(String locationId) {
        return this.records.stream()
                           .anyMatch(rec -> rec.getLocationId().equals(locationId));
    }

    /**
     * Records an action in a location, once per pair and only if it has definitions.
     *
     * @param locationId the location where the action is done
     * @param action     the player action
     * @return true if a new record was made
     */
    public boolean observe(String locationId, String action) {
        List<ObservationDefinition> applicable = definitionsFor(locationId, action);

        if (applicable.isEmpty() || isRecorded(locationId, action)) {
            return false;
        }

        this.records.add(new ObservationRecord(locationId, action, applicable));
        return true;
    }

    /**
     * Finds the definitions of an action in a location.
     *
     * @param locationId the location where the action is done
     * @param action     the player action
     * @return the definitions, or empty list
     */
    private List<ObservationDefinition> definitionsFor(String locationId, String action) {
        return this.definitions
            .getOrDefault(locationId, Map.of())
            .getOrDefault(action, List.of());
    }

    /**
     * Checks whether a pair of location and action has been recorded.
     *
     * @param locationId the location where the action was done
     * @param action     the player action
     * @return true if a record exists for the pair
     */
    private boolean isRecorded(String locationId, String action) {
        for (ObservationRecord record : this.records) {
            if (record.getLocationId().equals(locationId)
                && record.getAction().equals(action)
            ) {
                return true;
            }
        }

        return false;
    }
}
