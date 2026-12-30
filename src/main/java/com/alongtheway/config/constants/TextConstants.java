package com.alongtheway.config.constants;

/**
 * Contains general text constants.
 */
public abstract class TextConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected TextConstants() {
    }

    public static final String EMPTY = "";
    public static final String SPACE = " ";
    public static final String PLAYER_PLACEHOLDER = "{player}";
    public static final String NEW_LINE = "\n";
    public static final String LIST_SEPARATOR = ", ";
    public static final String KEY_SEPARATOR = "/";
    public static final String LINE_SEPARATOR = "----------";
    public static final String NORMALIZE_FILTER_REGEX = "[^a-z0-9 ]";
    public static final String WHITESPACE_REGEX = "\\s+";
    public static final String WORD_BOUNDARY_REGEX = "\\b";
}