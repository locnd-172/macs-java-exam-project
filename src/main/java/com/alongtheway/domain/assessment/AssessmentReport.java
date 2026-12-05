package com.alongtheway.domain.assessment;

import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;

import java.util.Map;

/**
 * Holds the results of the player's assessment.
 */
public class AssessmentReport {

    /**
     * Archetype assigned to the player based on the assessment.
     */
    private final Archetype archetype;

    /**
     * Scores recorded for each assessment dimension.
     */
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

    /**
     * Returns the player's archetype.
     *
     * @return the archetype
     */
    public Archetype getArchetype() {
        return archetype;
    }

    /**
     * Returns the score of each assessment dimension.
     *
     * @return the dimension scores
     */
    public Map<AssessmentDimension, Double> getScores() {
        return scores;
    }

    /**
     * Prints the archetype and the score of each dimension.
     *
     * @return the report text
     */
    public String toDisplayString() {
        StringBuilder result = new StringBuilder(GameConstants.Report.HEADER);

        if (archetype == null) {
            result.append(GameConstants.Report.NO_ARCHETYPE);
        } else {
            result.append(String.format(
                GameConstants.Report.ARCHETYPE,
                archetype.getName(),
                archetype.getDescription()
            ));
        }

        result.append(GameConstants.Report.SCORES_HEADER);
        for (Map.Entry<AssessmentDimension, Double> score : scores.entrySet()) {
            result.append(String.format(
                GameConstants.Report.SCORE_LINE,
                score.getKey(),
                score.getValue()
            ));
        }

        return result.toString();
    }

}