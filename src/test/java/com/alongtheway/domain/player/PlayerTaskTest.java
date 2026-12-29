package com.alongtheway.domain.player;

import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests the Player, Inventory and Item classes.
 */
class PlayerTaskTest {

    private Location cottage;
    private Location cafe;
    private Journal journal;
    private Player player;
    private Item key;

    /**
     * Creates the objects needed for each test.
     */
    @BeforeEach
    void setUp() {
        cottage = new Location("cottage", "Cottage", Arrays.asList("home"));
        cafe = new Location("cafe", "Little Corner Cafe", Arrays.asList("coffee " +
                                                                                                            "shop")
        );

        journal = new Journal();
        player = new Player("Test Player", cottage, journal);
        key = new Item("old-key", "Old Key", Arrays.asList("rusty key", "small key"));
    }

    @Test
    void playerHasCorrectStartingLocation() {
        assertSame(cottage, player.getLocation());
    }

    @Test
    void playerLocationCanBeUpdated() {
        player.setLocation(cafe);

        assertSame(cafe, player.getLocation());
    }

    @Test
    void playerHasJournal() {
        assertSame(journal, player.getJournal());
    }

    @Test
    void itemStoresNameCorrectly() {
        assertEquals("Old Key", key.getName());
    }

    @Test
    void itemCanBeFoundUsingAlias() {
        assertTrue(key.matches("rusty key"));
    }

    @Test
    void itemMatchingIgnoresCase() {
        assertTrue(key.matches("OLD KEY"));
    }

    @Test
    void playerCanTakeAnItem() {
        assertTrue(player.takeItem(key));
    }

    @Test
    void inventoryContainsAddedItem() {
        player.takeItem(key);

        assertTrue(player.getInventory().contains(key.getItemId()));
    }

    @Test
    void inventoryHasCorrectNumberOfItems() {
        player.takeItem(key);

        assertEquals(1, player.getInventory().getItems().size());
    }

    @Test
    void inventoryRejectsDuplicateItems() {
        player.takeItem(key);

        assertFalse(player.takeItem(key));
        assertEquals(1, player.getInventory().getItems().size());
    }
}
