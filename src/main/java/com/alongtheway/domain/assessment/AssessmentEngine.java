package com.alongtheway.domain.assessment;

import com.alongtheway.config.GameConstants;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Calculates the dimension scores and the archetype from the actions the player did.
 */
public class AssessmentEngine {

    /**
     * Archetypes used to determine the player's assessment result.
     */
    private final List<Archetype> archetypes;

    /**
     * Observations defined by game, identified by `location/action/target`.
     */
    private final Map<String, Map<AssessmentDimension, Integer>> allObservations;

    /**
     * Creates an engine from the available archetypes and observations.
     *
     * @param archetypes      archetypes to compare with the player's scores
     * @param allObservations observations indexed by location/action/target
     */
    public AssessmentEngine(
        List<Archetype> archetypes,
        Map<String, Map<AssessmentDimension, Integer>> allObservations
    ) {
        this.archetypes = List.copyOf(archetypes);
        this.allObservations = allObservations;
    }

    /**
     * Generates an assessment report from the actions the player did.
     * <p>
     * Flows:
     * observed actions -> scores -> match archetype -> report
     *
     * @param observedActions the keys of the actions, as `location/action/target`
     * @return the player's assessment report
     */
    public AssessmentReport report(Set<String> observedActions) {
        Map<AssessmentDimension, Double> scores = calculateScores(observedActions);
        return new AssessmentReport(matchArchetype(scores), scores);
    }

    /**
     * Calculates the score of each dimension from the actions the player did.
     * <p>
     * Example:
     * SOCIABILITY [3, 4] -> 87.5, OPENNESS [] -> no score
     *
     * @param observedActions the keys of the actions, as `location/action/target`
     * @return the score of each dimension that has a value
     */
    private Map<AssessmentDimension, Double> calculateScores(Set<String> observedActions) {
        Map<AssessmentDimension, Double> scores = new EnumMap<>(AssessmentDimension.class);

        for (AssessmentDimension dimension : AssessmentDimension.values()) {
            List<Integer> values = findValues(dimension, observedActions);
            if (!values.isEmpty()) {
                double score = calculateDimensionScore(values);
                scores.put(dimension, score);
            }
        }

        return scores;
    }

    /**
     * Finds the values that the observed actions give to a dimension.
     * <p>
     * Example:
     * SOCIABILITY: talk/daniel 3, take/compass none, talk/emma 4
     * -> [3, 4]
     *
     * @param dimension       the dimension
     * @param observedActions the keys of the actions, as `location/action/target`
     * @return the values, empty if no action has one
     */
    private List<Integer> findValues(AssessmentDimension dimension, Set<String> observedActions) {
        List<Integer> values = new ArrayList<>();

        for (String key : observedActions) {
            Map<AssessmentDimension, Integer> observation = this.allObservations.getOrDefault(key, Map.of());
            if (observation.containsKey(dimension)) {
                values.add(observation.get(dimension));
            }
        }

        return values;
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
}
