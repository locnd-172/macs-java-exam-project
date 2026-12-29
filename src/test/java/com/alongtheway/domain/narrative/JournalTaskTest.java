package com.alongtheway.domain.narrative;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Journal and JournalEntry classes.
 */
class JournalTaskTest {

    private Journal journal;
    private JournalEntry cafeEntry;
    private JournalEntry gardenerEntry;

    /**
     * Creates the objects needed for each test.
     */
    @BeforeEach
    void setUp() {

        journal = new Journal();

        cafeEntry = new JournalEntry("Sometimes a small conversation can change someone's day.");

        gardenerEntry = new JournalEntry("Taking care of something requires patience.");
    }

    @Test
    void journalEntryStoresContentCorrectly() {

        assertEquals("Sometimes a small conversation can change someone's day.", cafeEntry.getContent());
    }

    @Test
    void journalCanRetrieveAddedEntries() {

        journal.addJournalEntry("cafe", cafeEntry);
        journal.addJournalEntry("garden", gardenerEntry);

        assertEquals(cafeEntry.getContent() + "\n" + gardenerEntry.getContent(), journal.toDisplayString());
    }

    @Test
    void journalDisplaysEmptyMessageWhenThereAreNoEntries() {

        assertEquals("Your journal is empty.", journal.toDisplayString());
    }

    @Test
    void journalDisplaysAllEntries() {

        journal.addJournalEntry("cafe", cafeEntry);
        journal.addJournalEntry("garden", gardenerEntry);

        String result = journal.toDisplayString();

        assertTrue(result.contains("Sometimes a small conversation can change someone's day."));
        assertTrue(result.contains("Taking care of something requires patience."));
    }
}
