package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Stores reflections linked to the player's actions for the end-game summary.
 */
public class Journal {

    /** Reflections indexed by location, in insertion order. */
    private final Map<String, JournalEntry> entries = new LinkedHashMap<>();

    /**
     * Sets the latest reflection for a location, preserving its position in the journal.
     *
     * @param locationId location the reflection belongs to
     * @param entry reflection to display
     */
    public void setReflection(String locationId, JournalEntry entry) {
        entries.put(locationId, entry);
    }

    /**
     * Creates a readable string containing all journal entries.
     *
     * @return formatted journal contents
     */
    public String toDisplayString() {
        if (entries.isEmpty()) {
            return GameConstants.Journal.EMPTY_MESSAGE;
        }

        StringJoiner result = new StringJoiner(GameConstants.Text.NEW_LINE);
        for (JournalEntry entry : entries.values()) {
            result.add(entry.getContent());
        }

        return result.toString();
    }
}
