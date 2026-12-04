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

    private static final String ACTION = "action";
    private static final String TARGET = "target";
    private static final String CONTENT = "content";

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
     * @return the entries by action and target ID
     */
    public Map<String, Map<String, JournalEntry>> load() {
        Map<String, Map<String, JournalEntry>> entries = new LinkedHashMap<>();
        for (JsonNode node : root) {
            entries.computeIfAbsent(
                       text(node, ACTION),
                       k -> new LinkedHashMap<>()
                   )
                   .put(text(node, TARGET), new JournalEntry(text(node, CONTENT)));
        }
        return entries;
    }
}