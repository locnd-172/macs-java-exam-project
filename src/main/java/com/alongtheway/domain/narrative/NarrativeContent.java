package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.util.TextUtils;

import java.util.List;
import java.util.Map;

/**
 * Stores the narrative responses for locations, characters, and items.
 */
public class NarrativeContent {
    // Key used to identify responses shown after an event.
    public static final String AFTER = "after";
    // Key used for location arrival responses.
    private static final String ARRIVAL = "arrival";
    // Key used for item examination responses.
    private static final String EXAMINE = "examine";
    // Key used for character encounter responses.
    private static final String ENCOUNTER = "encounter";
    // Key used for default character responses.
    private static final String DEFAULT = "default";

    // Text displayed when the game starts.
    private final String intro;
    // Text displayed when the game ends.
    private final String ending;
    // Narrative responses associated with each location.
    private final Map<String, Map<String, String>> locationResponses;
    // Narrative responses associated with each character.
    private final Map<String, Map<String, String>> characterResponses;
    // Narrative responses associated with each item.
    private final Map<String, Map<String, String>> itemResponses;

    /**
     * Creates a narration without any text.
     */
    public NarrativeContent() {
        this("", "", Map.of(), Map.of(), Map.of());
    }

    /**
     * Creates a narration.
     *
     * @param intro              the text shown when a game starts
     * @param ending             the text shown when the game ends, before the report
     * @param locationResponses  the responses of each location
     * @param characterResponses the responses of each character
     * @param itemResponses      the responses of each item
     */
    public NarrativeContent(
        String intro,
        String ending,
        Map<String, Map<String, String>> locationResponses,
        Map<String, Map<String, String>> characterResponses,
        Map<String, Map<String, String>> itemResponses
    ) {
        this.intro = intro;
        this.ending = ending;
        this.locationResponses = locationResponses;
        this.characterResponses = characterResponses;
        this.itemResponses = itemResponses;
    }

    /**
     * Returns the text shown when a game starts.
     *
     * @return the intro, never null
     */
    public String getIntro() {
        return this.intro;
    }

    /**
     * Returns the text shown when the game ends, before the report.
     *
     * @return the ending, never null
     */
    public String getEnding() {
        return this.ending;
    }

    /**
     * Picks the text for the character, else the item, else the location.
     *
     * @param location  the location, or null
     * @param character the character, or null
     * @param item      the item, or null
     * @param topic     what is asked, or done with the item, or the response key of a location, or null
     * @return the message to show, never null
     */
    public String message(Location location, Character character, Item item, String topic) {
        String text = null;

        if (character != null) {
            text = characterMessage(character.getCharacterId(), topic);
        } else if (item != null) {
            String key = topic == null || topic.isBlank() ? EXAMINE : topic;
            text = find(this.itemResponses, item.getItemId(), key);
        } else if (location != null) {
            String key = topic == null || topic.isBlank() ? ARRIVAL : topic;
            text = find(this.locationResponses, location.getLocationId(), key);
        }

        return text != null ? text : GameConstants.Messages.GENERIC_NARRATION;
    }

    /**
     * Picks a character's text by topic: encounter if none, else the matching one, else default.
     *
     * @param characterId the character's ID
     * @param topic       what is asked, or null
     * @return the text, or null if the character has none
     */
    private String characterMessage(String characterId, String topic) {
        if (topic == null || topic.isBlank()) {
            return find(characterResponses, characterId, ENCOUNTER);
        }

        Map<String, String> responses = characterResponses.getOrDefault(characterId, Map.of());
        for (Map.Entry<String, String> response : responses.entrySet()) {
            String subject = response.getKey();
            boolean isTopic = !subject.equals(ENCOUNTER) && !subject.equals(DEFAULT);
            if (isTopic && TextUtils.match(topic, List.of(subject))) {
                return response.getValue();
            }
        }
        return responses.get(DEFAULT);
    }

    /**
     * Looks up one response of an entry.
     *
     * @param responses the responses of a location, character or item
     * @param id        the ID of the entry
     * @param key       the response key (subject)
     * @return the text, or null if there is none
     */
    private String find(
        Map<String, Map<String, String>> responses,
        String id,
        String key
    ) {
        return responses.getOrDefault(id, Map.of()).get(key);
    }
}