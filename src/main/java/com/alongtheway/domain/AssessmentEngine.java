package com.alongtheway.domain;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.assessment.Archetype;
import com.alongtheway.domain.assessment.AssessmentDimension;
import com.alongtheway.domain.assessment.AssessmentReport;
import com.alongtheway.domain.assessment.Dimension;

/**
 * Calculates the dimension scores and the archetype from the actions the player did.
 */
public class AssessmentEngine {

    /**
     * Archetypes used to determine the player's assessment result.
     */
    private final List<Archetype> archetypes;

    /**
     * Scoring definitions indexed by location/action/target.
     */
    private final Map<String, List<Dimension>> observations;

    /**
     * Creates an engine from the available archetypes and action scoring definitions.
     *
     * @param archetypes archetypes to compare with the player's scores
     * @param observations scoring dimensions indexed by location/action/target
     */
    public AssessmentEngine(
        List<Archetype> archetypes,
        Map<String, List<Dimension>> observations
    ) {
        this.archetypes = List.copyOf(archetypes);
        this.observations = observations;
    }

    /**
     * Generates an assessment report from the actions the player did.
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
     *
     * @param observedActions the keys of the actions, as `location/action/target`
     * @return the score of each dimension that has a value
     */
    private Map<AssessmentDimension, Double> calculateScores(Set<String> observedActions) {
        Map<AssessmentDimension, List<Integer>> values = new EnumMap<>(AssessmentDimension.class);

        for (String key : observedActions) {
            for (Dimension definition : this.observations.getOrDefault(key, List.of())) {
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

        return scores;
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
