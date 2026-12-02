package com.alongtheway.domain.assessment;

import com.alongtheway.config.enums.AssessmentDimension;

public class ObservationDefinition {

    private final AssessmentDimension dimension;
    private final int value;

    /**
     * Creates the definition of an observation.
     *
     * @param dimension the assessment dimension
     * @param value     the observed value, from MIN_VALUE to MAX_VALUE
     */
    public ObservationDefinition(AssessmentDimension dimension, int value) {
        this.dimension = dimension;
        this.value = value;
    }

    public AssessmentDimension getDimension() {
        return this.dimension;
    }

    public int getValue() {
        return this.value;
    }
}
