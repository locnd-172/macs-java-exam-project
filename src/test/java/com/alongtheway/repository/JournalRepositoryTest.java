package com.alongtheway.repository;

import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.util.TextUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JournalRepositoryTest {

    private Map<String, JournalEntry> entries;

    @BeforeEach
    void setUp() throws IOException {
        entries = new JournalRepository("/com/alongtheway/fixture/journals.json").load();
    }

    @Test
    void missingFileFails() {
        assertThrows(IOException.class, () -> new JournalRepository("/com/alongtheway/fixture/missing.json"));
    }

    @Test
    void loadsEntriesByKey() {
        assertEquals(2, entries.size());

        JournalEntry board = entries.get(TextUtils.key("pickup", "examine", "board"));
        assertNotNull(board);
        assertEquals("The station reports every morning, from the top of the mountain.", board.getContent());

        assertEquals(
            "Emma says the forest bridge shook last week. No one has fixed it.",
            entries.get(TextUtils.key("crossroads", "assist", "emma")).getContent()
        );
    }

    @Test
    void unknownKeyHasNoEntry() {
        assertNull(entries.get(TextUtils.key("pickup", "take", "board")));
    }
}
