package com.alongtheway.domain.narrative;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

import com.alongtheway.config.GameConstants;

/**
 * Stores journal entries linked to the player's actions for the end-game summary.
 */
public class Journal {

    /** Journal entries indexed by location, in insertion order. */
    private final Map<String, JournalEntry> entries = new LinkedHashMap<>();

    /**
     * Adds the latest journal entry for a location.
     *
     * @param locationId location the journal entry belongs to
     * @param entry journal entry to display
     */
    public void addJournalEntry(String locationId, JournalEntry entry) {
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
