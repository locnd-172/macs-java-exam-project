package com.alongtheway.domain.assessment;

import com.alongtheway.config.enums.AssessmentDimension;

public class ObservationDefinition {

    private final AssessmentDimension dimension;
    private final int value;
    private final double weight;

    /**
     * Creates the definition of an observation.
     *
     * @param dimension the assessment dimension
     * @param value     the observed value
     * @param weight    the weight of the observation
     */
    public ObservationDefinition(AssessmentDimension dimension, int value, double weight) {
        this.dimension = dimension;
        this.value = value;
        this.weight = weight;
    }

    public AssessmentDimension getDimension() {
        return this.dimension;
    }

    public int getValue() {
        return this.value;
    }

    public double getWeight() {
        return this.weight;
    }
}
