package com.alongtheway.domain.assessment;

import java.util.Map;

import com.alongtheway.config.enums.AssessmentDimension;

public class AssessmentReport {

    private final Archetype archetype;
    private final Map<AssessmentDimension, Double> scores;

    /**
     * Creates an assessment report.
     *
     * @param archetype the archetype
     * @param scores    the score of each dimension
     */
    public AssessmentReport(Archetype archetype, Map<AssessmentDimension, Double> scores) {
        this.archetype = archetype;
        this.scores = scores;
    }

    public Archetype getArchetype() {
        return archetype;
    }

    public Map<AssessmentDimension, Double> getScores() {
        return scores;
    }

}
