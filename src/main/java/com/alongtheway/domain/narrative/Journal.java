package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Stores reflections linked to the player's actions for the end-game summary.
 */
public class Journal {

    /** Reflections indexed by location, in insertion order. */
    private final Map<String, JournalEntry> entries = new LinkedHashMap<>();

    /**
     * Adds a new entry to the journal.
     *
     * @param entry the journal entry to add
     */
    public void addEntry(JournalEntry entry) {
        if (entry != null) {
            entries.put(entry.getContent(), entry);
        }
    }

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
     * Returns all entries stored in the journal.
     *
     * @return a list of journal entries
     */
    public List<JournalEntry> listEntries() {
        return new ArrayList<>(entries.values());
    }

    /**
     * Returns the number of entries in the journal.
     *
     * @return number of entries
     */
    public int size() {
        return entries.size();
    }

    /**
     * Checks whether the journal has any entries.
     *
     * @return true if the journal is empty
     */
    public boolean isEmpty() {
        return entries.isEmpty();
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
