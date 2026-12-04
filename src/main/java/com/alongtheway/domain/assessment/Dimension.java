package com.alongtheway.domain.assessment;

import com.alongtheway.config.enums.AssessmentDimension;

/**
 * Represents an observed value for an assessment dimension.
 */
public class Dimension {

    private final AssessmentDimension dimension;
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