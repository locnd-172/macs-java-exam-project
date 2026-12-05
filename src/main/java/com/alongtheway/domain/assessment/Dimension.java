package com.alongtheway.domain.assessment;

import com.alongtheway.config.enums.AssessmentDimension;

/**
 * Represents an observed value for an assessment dimension.
 */
public class Dimension {

    /**
     * Assessment dimension associated with this observation.
     */
    private final AssessmentDimension dimension;

    /**
     * Observed value for the assessment dimension.
     */
    private final int value;

    /**
     * Creates the definition of an observation.
     *
     * @param dimension the assessment dimension
     * @param value     the observed value, from MIN_VALUE to MAX_VALUE
     */
    public Dimension(AssessmentDimension dimension, int value) {
        this.dimension = dimension;
        this.value = value;
    }

    /**
     * Returns the assessment dimension.
     *
     * @return the dimension
     */
    public AssessmentDimension getDimension() {
        return this.dimension;
    }

    /**
     * Returns the observed value.
     *
     * @return the value
     */
    public int getValue() {
        return this.value;
    }
}