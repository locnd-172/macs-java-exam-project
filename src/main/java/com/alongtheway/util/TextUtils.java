package com.alongtheway.util;

import com.alongtheway.config.GameConstants;

import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Provides helper methods for normalizing and matching text.
 */
public final class TextUtils {

    /**
     * Prevents creating instances of this utility class.
     */
    private TextUtils() {
    }

    /**
     * Builds a key from its parts, joined by the key separator.
     * A part that is null or blank is left out, so no empty segment is added.
     *
     * @param parts the parts of the key, usually location, action and target (a character or an item)
     * @return the key - `location/action/target`, or fewer segments when a part is missing
     */
    public static String key(String... parts) {
        StringBuilder key = new StringBuilder();

        for (String part : parts) {
            if (part == null || part.isBlank()) {
                continue;
            }
            if (!key.isEmpty()) {
                key.append(GameConstants.Text.KEY_SEPARATOR);
            }
            key.append(part);
        }

        return key.toString();
    }

    /**
     * Normalizes text for comparison:
     * 1. lowercases
     * 2. replaces characters other than letters, digits, and spaces with a space
     * 3. trims leading and trailing whitespace
     * 4. collapses repeated whitespace into a single space
     *
     * @param value the text to normalize
     * @return the normalized text, or an empty string when the value is null
     */
    public static String normalize(String value) {
        if (value == null) {
            return GameConstants.Text.EMPTY;
        }
        return value.toLowerCase(Locale.ROOT)
                    .replaceAll(GameConstants.Text.NORMALIZE_FILTER_REGEX, GameConstants.Text.SPACE)
                    .trim()
                    .replaceAll(GameConstants.Text.WHITESPACE_REGEX, GameConstants.Text.SPACE);
    }

    /**
     * Matches a query against any candidate.
     * Both sides are normalized and compared as whole words in either direction.
     * A null candidate list does not match.
     *
     * @param query      the input text
     * @param candidates the candidate to check
     * @return true when the query matches any candidate
     */
    public static boolean matches(String query, List<String> candidates) {
        String normalizedQuery = normalize(query);

        if (normalizedQuery.isBlank() || candidates == null) {
            return false;
        }

        return candidates.stream()
                         .anyMatch(candidate -> matchesNormalized(normalizedQuery, candidate));
    }

    /**
     * Checks whether two normalized strings contain each other as whole words.
     *
     * @param normalizedQuery the normalized input text
     * @param candidate       the candidate text to compare
     * @return true if either string contains the other as whole words
     */
    private static boolean matchesNormalized(String normalizedQuery, String candidate) {
        String normalizedCandidate = normalize(candidate);

        if (normalizedCandidate.isBlank()) {
            return false;
        }

        return containsWholeWords(normalizedQuery, normalizedCandidate)
            || containsWholeWords(normalizedCandidate, normalizedQuery);
    }

    /**
     * Checks whether the given words appear in the text as whole words.
     *
     * @param text  the text to search
     * @param words the words to find
     * @return true if the words are found as a whole-word match
     */
    private static boolean containsWholeWords(String text, String words) {
        String boundary = GameConstants.Text.WORD_BOUNDARY_REGEX;
        String pattern = boundary + Pattern.quote(words) + boundary;
        return Pattern.compile(pattern).matcher(text).find();
    }
}