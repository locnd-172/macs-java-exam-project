package com.alongtheway.domain;

import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.assessment.Archetype;
import com.alongtheway.domain.assessment.AssessmentReport;
import com.alongtheway.domain.assessment.Dimension;
import com.alongtheway.domain.assessment.ObservationRecord;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * Records player actions and uses them to calculate an assessment report.
 */
public class AssessmentEngine {

    /**
     * Archetypes used to determine the player's assessment result.
     */
    private final List<Archetype> archetypes;

    /**
     * Observation definitions organised by location, action, and target.
     */
    private final Map<String, Map<String, Map<String, List<Dimension>>>> observations;

    /**
     * Observations recorded from the player's actions.
     */
    private final List<ObservationRecord> records = new ArrayList<>();

    /**
     * Creates the assessment engine.
     *
     * @param archetypes   the archetypes a player can match
     * @param observations the observation definitions of each location, by action and target
     */
    public AssessmentEngine(
        List<Archetype> archetypes,
        Map<String, Map<String, Map<String, List<Dimension>>>> observations
    ) {
        this.archetypes = List.copyOf(archetypes);
        this.observations = observations;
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
     * Checks if an action on a target has observations in a location.
     *
     * @param locationId the location where the action is done
     * @param action     the action
     * @param targetId   the ID of the character or item the action is done on
     * @return true if there are observations for it
     */
    public boolean hasObservations(String locationId, String action, String targetId) {
        return !observationFor(locationId, action, targetId).isEmpty();
    }

    /**
     * Records an action on a target in a location.
     *
     * @param locationId the location where the action is done
     * @param action     the player action
     * @param targetId   the ID of the character or item the action is done on
     * @return true if a new record was made
     */
    public boolean observe(String locationId, String action, String targetId) {
        List<Dimension> applicable = observationFor(locationId, action, targetId);

        if (applicable.isEmpty() || hasRecord(locationId)) {
            return false;
        }

        this.records.add(new ObservationRecord(locationId, action, targetId, applicable));
        return true;
    }

    /**
     * Generates an assessment report using the recorded observations.
     *
     * @return the player's assessment report
     */
    public AssessmentReport report() {
        Map<AssessmentDimension, List<Integer>> values = new EnumMap<>(AssessmentDimension.class);

        for (ObservationRecord record : this.records) {
            for (Dimension definition : record.getDimensions()) {
                AssessmentDimension dimension = definition.getDimension();
                values.computeIfAbsent(dimension, k -> new ArrayList<>())
                      .add(definition.getValue());
            }
        }

        Map<AssessmentDimension, Double> scores = new EnumMap<>(AssessmentDimension.class);
        for (Map.Entry<AssessmentDimension, List<Integer>> entry : values.entrySet()) {
            scores.put(
                entry.getKey(),
                calculateDimensionScore(entry.getValue())
            );
        }

        return new AssessmentReport(matchArchetype(scores), scores);
    }

    /**
     * Converts the values to scale 0 - MAX_SCORE.
     *
     * @param values the dimension values
     * @return the scaled score
     */
    private double calculateDimensionScore(List<Integer> values) {
        double mean = values.stream()
                            .mapToInt(Integer::intValue)
                            .average()
                            .orElseThrow();

        int min = GameConstants.Assessment.MIN_VALUE;
        int max = GameConstants.Assessment.MAX_VALUE;

        return (mean - min) / (max - min) * GameConstants.Assessment.MAX_SCORE;
    }

    /**
     * Finds the archetype with best match from dimensions' scores.
     *
     * @param scores the score of each dimension
     * @return the archetype, or null if no matches
     */
    private Archetype matchArchetype(Map<AssessmentDimension, Double> scores) {
        Archetype best = null;
        double bestMatch = GameConstants.Assessment.MID_SCORE;

        for (Archetype archetype : this.archetypes) {
            double match = archetype.match(scores);
            if (match > bestMatch) {
                best = archetype;
                bestMatch = match;
            }
        }

        return best;
    }

    /**
     * Finds the observations of an action on a target in a location.
     *
     * @param locationId the location where the action is done
     * @param action     the player action
     * @param targetId   the ID of the character or item the action is done on
     * @return the observations, or empty list
     */
    private List<Dimension> observationFor(
        String locationId,
        String action,
        String targetId
    ) {
        return this.observations
            .getOrDefault(locationId, Map.of())
            .getOrDefault(action, Map.of())
            .getOrDefault(targetId, List.of());
    }
}