package com.alongtheway.domain.narrative;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests the Journal class.
 */
class JournalTaskTest {

    private Journal journal;
    private String cafeEntry;
    private String gardenerEntry;

    /**
     * Creates the objects needed for each test.
     */
    @BeforeEach
    void setUp() {

        cafeEntry = "Sometimes a small conversation can change someone's day.";

        gardenerEntry = "Taking care of something requires patience.";

        journal = new Journal(Map.of("cafe/help/emma", cafeEntry, "garden/help/liam", gardenerEntry));
    }

    @Test
    void journalCanRetrieveAddedEntries() {

        journal.addEntry("cafe", "cafe/help/emma");
        journal.addEntry("garden", "garden/help/liam");

        assertEquals(cafeEntry + "\n" + gardenerEntry, journal.toDisplayString());
    }

    @Test
    void journalDisplaysEmptyMessageWhenThereAreNoEntries() {

        assertEquals("Your journal is empty.", journal.toDisplayString());
    }

    @Test
    void journalDisplaysAllEntries() {

        journal.addEntry("cafe", "cafe/help/emma");
        journal.addEntry("garden", "garden/help/liam");

        String result = journal.toDisplayString();

        assertTrue(result.contains("Sometimes a small conversation can change someone's day."));
        assertTrue(result.contains("Taking care of something requires patience."));
    }
}
