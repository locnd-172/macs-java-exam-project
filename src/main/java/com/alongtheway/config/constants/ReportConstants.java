package com.alongtheway.config.constants;

public abstract class ReportConstants {
    protected ReportConstants() {
    }

    public static final String HEADER = "===== YOUR REPORT =====\n";
    public static final String ARCHETYPE = "\nYour archetype: %s\n%s\n";
    public static final String NO_ARCHETYPE = "\nYour profile is not clear yet.\n";
    public static final String SCORES_HEADER = "\nMade up of:\n";
    public static final String SCORE_LINE = "  %s: %.0f\n";
}
