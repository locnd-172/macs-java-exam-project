package com.alongtheway.domain.narrative;

/**
 * Represents one entry in the player's journal.
 * Each entry contains some content.
 */
public class JournalEntry {

    /**
     * Text content stored in this journal entry.
     */
    private String content;

    /**
     * Creates a new journal entry.
     *
     * @param content the content of the entry
     */
    public JournalEntry(String content) {
        this.content = content;
    }

    /**
     * Builds the key for entry of a clue.
     *
     * @param locationId the ID of the location
     * @param action     the action
     * @param targetId   the ID of the target (a character or an item)
     * @return the key - `location/action/target`
     */
    public static String key(String locationId, String action, String targetId) {
        return locationId + "/" + action + "/" + targetId;
    }

    /**
     * Returns the content of this entry.
     *
     * @return the entry content
     */
    public String getContent() {
        return content;
    }

    /**
     * Returns a readable representation of the entry.
     *
     * @return the content
     */
    @Override
    public String toString() {
        return content;
    }
}