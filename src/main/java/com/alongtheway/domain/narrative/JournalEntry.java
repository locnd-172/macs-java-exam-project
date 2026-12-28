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
     * Returns the content of this entry.
     *
     * @return the entry content
     */
    public String getContent() {
        return content;
    }
}