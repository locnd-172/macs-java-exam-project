package com.alongtheway.domain.world;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    @Test
    void testNameMatch() {
        Item item = new Item("old-photograph", "Old photograph", List.of("picture", "photo"));
        assertTrue(item.matches("old photograph"));
        assertTrue(item.matches("photograph"));
    }

    @Test
    void testAliasMatch() {
        Item item = new Item(
            "old-photograph",
            "Old photograph",
            List.of("Picture", "PHOTO", "Family-Snapshot")
        );
        assertTrue(item.matches("PHOTO"));
        assertTrue(item.matches("FAMILY SNAPSHOT"));
        assertTrue(item.matches("picture"));
        assertFalse(item.matches("keepsake"));
    }

    @Test
    void testInvalidQuery() {
        Item item = new Item("old-photograph", "Old photograph", List.of("picture"));
        assertFalse(item.matches(" "));
        assertFalse(item.matches("!!!"));
        assertFalse(item.matches("journal"));
    }

    @Test
    void testWholeWordMatch() {
        Item item = new Item("old-book", "old book", List.of("book", "novel"));

        assertTrue(item.matches("read the book"));
        assertFalse(item.matches("notebook"));
    }

    @Test
    void testName() {
        Item item = new Item("old-photograph", "Old Photograph", List.of("picture"));
        assertEquals("Old Photograph", item.getName());
    }
}
