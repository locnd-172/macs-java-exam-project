package com.alongtheway.config.constants;

/**
 * Contains common text values and patterns used throughout the game.
 */
public abstract class TextConstants {

    /**
     * Prevents creating instances of this class.
     */
    protected TextConstants() {
    }

    /**
     * Empty string.
     */
    public static final String EMPTY = "";

    /**
     * Single space character.
     */
    public static final String SPACE = " ";

    /**
     * New line character.
     */
    public static final String NEW_LINE = "\n";

    /**
     * Separator used between items in a list.
     */
    public static final String LIST_SEPARATOR = ", ";

    /**
     * Regex used to remove characters other than lowercase letters, numbers, and spaces.
     */
    public static final String NORMALIZE_FILTER_REGEX = "[^a-z0-9 ]";

    /**
     * Regex used to match one or more whitespace characters.
     */
    public static final String WHITESPACE_REGEX = "\\s+";

    /**
     * Regex used to match word boundaries.
     */
    public static final String WORD_BOUNDARY_REGEX = "\\b";
}