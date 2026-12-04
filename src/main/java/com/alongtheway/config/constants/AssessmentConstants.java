package com.alongtheway.config.constants;

/**
 * Contains constants used for player assessment.
 */
public abstract class AssessmentConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected AssessmentConstants() {
    }

    /**
     * Minimum allowed observation value.
     */
    public static final int MIN_VALUE = 0;

    /**
     * Maximum allowed observation value.
     */
    public static final int MAX_VALUE = 4;

    /**
     * Maximum assessment score.
     */
    public static final double MAX_SCORE = 100;

    /**
     * Middle value of the maximum assessment score.
     */
    public static final double MID_SCORE = MAX_SCORE / 2;
}