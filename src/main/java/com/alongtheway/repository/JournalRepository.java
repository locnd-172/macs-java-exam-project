package com.alongtheway.repository;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.JournalEntry;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import static com.alongtheway.repository.JsonUtils.text;

/**
 * Loads journal entries from a JSON file.
 */
public class JournalRepository {

    // JSON key for the location where an entry is discovered.
    private static final String LOCATION = "location";

    // JSON key for the action associated with an entry.
    private static final String ACTION = "action";

    // JSON key for the target associated with an entry.
    private static final String TARGET = "target";

    // JSON key containing the journal entry text.
    private static final String CONTENT = "content";

    // Root node containing the journal data loaded from JSON.
    private final JsonNode root;

    /**
     * Reads the journal file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public JournalRepository() throws IOException {
        this.root = JsonUtils.read(GameConstants.Resources.JOURNALS);
    }

    /**
     * Builds the journal entries.
     *
     * @return the entries by `location/action/target`
     */
    public Map<String, JournalEntry> load() {
        Map<String, JournalEntry> entries = new LinkedHashMap<>();
        for (JsonNode node : root) {
            String key = JournalEntry.key(
                text(node, LOCATION),
                text(node, ACTION),
                text(node, TARGET)
            );
            entries.put(key, new JournalEntry(text(node, CONTENT)));
        }
        return entries;
    }
}