package com.alongtheway.action.impl;

import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class InventoryActionTest {
    private Player player;

    private Item key;
    private Item book;

    private ActionFactory factory;
    private CommandParser parser;
    private GameSession session;

    @BeforeEach
    void setUp() {
        World world = new World();

        Location square = new Location("village-square", "village square", "village square description", List.of());
        world.addLocations(List.of(square));

        key = new Item("old key", List.of("key"));
        book = new Item("old book", List.of("book"));

        player = new Player("player01", "Test Player", square, new Journal());

        session = new GameSession(world, player, new AssessmentEngine(List.of(), Map.of()), Map.of());
        factory = new ActionFactory(new NarrativeContent());
        parser = new CommandParser();
    }

    @Test
    void testInventoryEmpty() {
        factory.create(parser.parse("inventory")).execute(session);
        assertEquals(GameConstants.Messages.INVENTORY_EMPTY, session.takeMessage());
    }

    @Test
    void testInventoryListsItems() {
        // one item
        player.takeItem(key);
        factory.create(parser.parse("inventory")).execute(session);
        assertEquals(
            String.format(GameConstants.Messages.INVENTORY_LIST, "old key"),
            session.takeMessage()
        );

        // more items
        player.takeItem(book);
        factory.create(parser.parse("i")).execute(session);
        assertEquals(
            String.format(GameConstants.Messages.INVENTORY_LIST, "old key, old book"),
            session.takeMessage()
        );
    }
}
