package com.alongtheway.config.constants;

/**
 * Contains the text used to generate the player's final report.
 */
public abstract class ReportConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected ReportConstants() {
    }

    /**
     * Header displayed at the start of the report.
     */
    public static final String HEADER = "===== YOUR REPORT =====\n";

    /**
     * Displays the player's archetype name and description.
     */
    public static final String ARCHETYPE = "\nYour archetype: %s\n%s\n";

    /**
     * Message shown when the player's archetype is not clear.
     */
    public static final String NO_ARCHETYPE = "\nYour profile is not clear yet.\n";

    /**
     * Header displayed before the assessment scores.
     */
    public static final String SCORES_HEADER = "\nMade up of:\n";

    /**
     * Format used to display an individual assessment score.
     */
    public static final String SCORE_LINE = "  %s: %.0f\n";
}