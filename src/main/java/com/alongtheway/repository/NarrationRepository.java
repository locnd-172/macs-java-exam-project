package com.alongtheway.repository;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.domain.narrative.NarrativeContent;

import static com.alongtheway.repository.JsonUtils.text;
import static com.alongtheway.repository.JsonUtils.textMap;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Loads the introduction and narrative responses from the world JSON file.
 *
 * <p>Reads the JSON with the external library Jackson.
 */
public class NarrationRepository {

    private static final String INTRO = "intro";
    private static final String ENDING = "ending";
    private static final String LOCATIONS = "locations";
    private static final String CHARACTERS = "characters";
    private static final String ITEMS = "items";
    private static final String ID = "id";
    private static final String RESPONSES = "responses";
    /**
     * Root node containing the world data loaded from JSON.
     */
    private final JsonNode root;

    /**
     * Reads the world file which also contains the responses.
     *
     * @throws IOException if the file is missing or is not valid JSON
     */
    public NarrationRepository() throws IOException {
        this(GameConstants.Resources.WORLD);
    }

    /**
     * Reads a file from a path.
     *
     * @param resource the path of the JSON file
     * @throws IOException if the file is missing or is not valid JSON
     */
    public NarrationRepository(String resource) throws IOException {
        this.root = JsonUtils.read(resource);
    }

    /**
     * Builds the narration (the intro, the ending, and responses based on location, character and item).
     *
     * @return the narration
     */
    public NarrativeContent load() {
        Map<String, Map<String, String>> locations = new LinkedHashMap<>();
        Map<String, Map<String, String>> characters = new LinkedHashMap<>();
        Map<String, Map<String, String>> items = new LinkedHashMap<>();

        for (JsonNode locationNode : root.path(LOCATIONS)) {
            String locationId = text(locationNode, ID);
            readResponses(locationNode, locationId, locations);

            for (JsonNode characterNode : locationNode.path(CHARACTERS)) {
                String key = JournalEntry.key(locationId, text(characterNode, ID));
                readResponses(characterNode, key, characters);
            }

            for (JsonNode itemNode : locationNode.path(ITEMS)) {
                if (itemNode.has(RESPONSES)) {
                    readResponses(itemNode, text(itemNode, ID), items);
                }
            }
        }

        String intro = text(root, INTRO);
        String ending = text(root, ENDING);
        return new NarrativeContent(intro, ending, locations, characters, items);
    }

    /**
     * Stores the responses of an entry under a key.
     *
     * @param node   the entry of a location, character or item
     * @param key    the key of the entry
     * @param target response object of the entry
     */
    private void readResponses(
        JsonNode node,
        String key,
        Map<String, Map<String, String>> target
    ) {
        target.put(key, textMap(node.path(RESPONSES)));
    }
}