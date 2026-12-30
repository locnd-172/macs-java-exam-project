package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Stores journal entries linked to the player's actions for the end-game summary.
 */
public class Journal {

    /**
     * Game journal entries, by the key `location/action/target`.
     */
    private final Map<String, String> allEntries;

    /**
     * Player's journal entries, in insertion order.
     */
    private final Map<String, String> entries = new LinkedHashMap<>();

    /**
     * Creates an empty journal.
     *
     * @param allEntries every journal entry of the game, by key
     */
    public Journal(Map<String, String> allEntries) {
        this.allEntries = allEntries;
    }

    /**
     * Adds the latest journal entry for a location.
     *
     * @param locationId location the journal entry belongs to
     * @param key        the key of the action - `location/action/target`
     */
    public void addEntry(String locationId, String key) {
        String entry = allEntries.get(key);
        if (entry != null) {
            entries.put(locationId, entry);
        }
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
        for (String entry : entries.values()) {
            result.add(entry);
        }

        return result.toString();
    }
}
