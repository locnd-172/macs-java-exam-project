package com.alongtheway.repository;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.JournalEntry;
import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads journal entries from a JSON file.
 *
 * <p> Reads the JSON with the external library Jackson.
 */
public class JournalRepository {
    /**
     * Root node containing the journal data loaded from JSON.
     */
    private final JsonNode root;

    /**
     * Reads the journal file.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public JournalRepository() throws IOException {
        this(GameConstants.Resources.JOURNALS);
    }

    /**
     * Reads a file from a path.
     *
     * @param resource the path of the JSON file
     * @throws IOException if the file is missing or is not valid JSON
     */
    public JournalRepository(String resource) throws IOException {
        this.root = JsonUtils.read(resource);
    }

    /**
     * Builds the journal entries.
     *
     * @return journal entries indexed by location/action/target
     */
    public Map<String, JournalEntry> load() {
        Map<String, JournalEntry> entries = new LinkedHashMap<>();
        JsonUtils.textMap(root).forEach((key, content) -> entries.put(key, new JournalEntry(content)));
        return entries;
    }
}
