package com.alongtheway.domain.assessment;

import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;

import java.util.Map;

/**
 * Represents a player archetype and its assessment dimension weights.
 */
public class Archetype {

    /**
     * Name of the player archetype.
     */
    private String name;

    /**
     * Description of the player archetype.
     */
    private String description;

    /**
     * Weights assigned to each assessment dimension.
     */
    private Map<AssessmentDimension, Double> weights;

    /**
     * Creates an archetype.
     *
     * @param name        the archetype's name
     * @param description the archetype's description
     * @param weights     the weight of dimension
     */
    public Archetype(String name, String description, Map<AssessmentDimension, Double> weights) {
        this.name = name;
        this.description = description;
        this.weights = weights;
    }

    /**
     * Returns the archetype's name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the archetype's description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns how much each dimension counts for this archetype.
     *
     * @return the weights, in the order they were declared
     */
    public Map<AssessmentDimension, Double> getWeights() {
        return weights;
    }

    /**
     * Calculates the weighted average of scores.
     *
     * @param scores the score of each dimension
     * @return the match, from 0 to MAX_SCORE
     */
    public double match(Map<AssessmentDimension, Double> scores) {
        double sumDimensionScores = 0;
        double sumDimensionWeights = 0;
        double midScore = GameConstants.Assessment.MID_SCORE;

        for (Map.Entry<AssessmentDimension, Double> weight : weights.entrySet()) {
            AssessmentDimension dimension = weight.getKey();

            double dimensionScore = scores.getOrDefault(dimension, midScore);
            double dimensionWeight = weight.getValue();

            sumDimensionScores += dimensionWeight * dimensionScore;
            sumDimensionWeights += dimensionWeight;
        }

        return sumDimensionWeights == 0
               ? midScore
               : sumDimensionScores / sumDimensionWeights;
    }
}