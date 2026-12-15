package com.alongtheway.domain.narrative;

import com.alongtheway.config.GameConstants;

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
     * Builds the key of a clue from its parts, joined by the key separator.
     * A part that is null or blank is left out, so no empty segment is added.
     *
     * @param parts the parts of the key, usually location, action and target (a character or an item)
     * @return the key - `location/action/target`, or fewer segments when a part is missing
     */
    public static String key(String... parts) {
        StringBuilder key = new StringBuilder();

        for (String part : parts) {
            if (part == null || part.isBlank()) {
                continue;
            }
            if (!key.isEmpty()) {
                key.append(GameConstants.Text.KEY_SEPARATOR);
            }
            key.append(part);
        }

        return key.toString();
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