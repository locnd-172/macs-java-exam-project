package com.alongtheway.domain.narrative;

import java.util.List;
import java.util.Map;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.util.TextUtils;

/**
 * Stores the narrative responses for locations, characters, and items.
 */
public class NarrativeContent {
    public static final String BLOCKED = "blocked";
    public static final String ARRIVAL = "arrival";
    public static final String CLEARED = "cleared";

    private static final String EXAMINE = "examine";
    private static final String ENCOUNTER = "encounter";
    private static final String DEFAULT = "default";

    /**
     * Text displayed when the game starts.
     */
    private final String intro;

    /**
     * Text displayed when the game ends.
     */
    private final String ending;

    /**
     * Narrative responses associated with each location.
     */
    private final Map<String, Map<String, String>> locationResponses;

    /**
     * Narrative responses of each character, by the key `location/character`.
     */
    private final Map<String, Map<String, String>> characterResponses;

    /**
     * Narrative responses associated with each item.
     */
    private final Map<String, Map<String, String>> itemResponses;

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
     * Picks the text of a location.
     *
     * @param location the location
     * @param topic    the response key, or null for arrival
     * @return the message to show, never null
     */
    public String message(Location location, String topic) {
        return messageOrGeneric(
            find(this.locationResponses,
                 location.getLocationId(),
                 topicOrDefault(topic, ARRIVAL)
            )
        );
    }

    /**
     * Picks the text of a character.
     *
     * @param location  the location of the character
     * @param character the character
     * @param topic     what is asked, or null
     * @return the message to show, never null
     */
    public String message(Location location, Character character, String topic) {
        return messageOrGeneric(characterMessage(location, character, topic));
    }

    /**
     * Picks the text of an item.
     *
     * @param location the location
     * @param item     the item
     * @param topic    what is done with the item, or null for examine
     * @return the message to show, never null
     */
    public String message(Location location, Item item, String topic) {
        return messageOrGeneric(itemMessage(location, item, topic));
    }

    /**
     * Returns the text, or the generic narration if there is none.
     *
     * @param text the text, or null
     * @return the message to show
     */
    private String messageOrGeneric(String text) {
        return text != null ? text : GameConstants.Messages.GENERIC_NARRATION;
    }

    /**
     * Picks an item's text by topic:
     * 1) based on the location ("location: topic item", e.g. "forest: use rope")
     * 2) the item's response.
     *
     * @param location the location, or null
     * @param item     the item
     * @param topic    what is done with the item, or null for examine
     * @return the text, or null if the item has none
     */
    private String itemMessage(Location location, Item item, String topic) {
        String itemId = item.getItemId();
        String key = topicOrDefault(topic, EXAMINE);

        if (location != null) {
            String text = find(this.locationResponses, location.getLocationId(), TextUtils.key(key, itemId));
            if (text != null) {
                return text;
            }
        }

        return find(this.itemResponses, itemId, key);
    }

    /**
     * Picks a character's text by topic: encounter if none, else the matching one, else default.
     *
     * @param location  the location of the character, or null
     * @param character the character
     * @param topic     what is asked, or null
     * @return the text, or null if the character has none
     */
    private String characterMessage(Location location, Character character, String topic) {
        String locationId = location == null ? null : location.getLocationId();
        String characterId = character.getCharacterId();

        Map<String, String> responses = this.characterResponses.getOrDefault(
            TextUtils.key(locationId, characterId),
            Map.of()
        );

        if (topic == null || topic.isBlank()) {
            return responses.get(ENCOUNTER);
        }

        for (String subject : responses.keySet()) {
            boolean isTopic = !subject.equals(ENCOUNTER) && !subject.equals(DEFAULT);
            if (isTopic && TextUtils.matches(topic, List.of(subject))) {
                return responses.get(subject);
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

    /**
     * Returns the topic, or the default topic if it is null or blank.
     *
     * @param topic        the topic, or null
     * @param defaultTopic the topic to use instead
     * @return the topic to look up
     */
    private String topicOrDefault(String topic, String defaultTopic) {
        return topic == null || topic.isBlank() ? defaultTopic : topic;
    }
}
