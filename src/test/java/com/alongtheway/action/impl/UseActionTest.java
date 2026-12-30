package com.alongtheway.action.impl;

import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.fixture.TestNarration;
import com.alongtheway.parser.CommandParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UseActionTest {
    private GameSession session;
    private ActionFactory factory;
    private CommandParser parser;
    private Item board;
    private Item journal;

    @BeforeEach
    void setUp() throws IOException {
        World world = new World();
        Location bridge = new Location("bridge", "bridge", List.of());
        world.addLocation(bridge);

        Player player = new Player("Test Player", bridge, new Journal(Map.of()));
        board = new Item("notice-board", "notice board", List.of("board"));
        journal = new Item("old-journal", "old journal", List.of("journal"));

        board.setUsable(true);
        journal.setUsable(true);

        player.takeItem(board);
        player.takeItem(journal);

        session = new GameSession(world, player);
        factory = new ActionFactory(TestNarration.content());
        parser = new CommandParser();
    }

    @Test
    void testUseItem() {
        factory.create(parser.parse("use board")).execute(session);
        assertEquals("Notice Board - use.", session.takeMessage());

        factory.create(parser.parse("try journal")).execute(session);
        assertEquals("The Mysterious Journal - use.", session.takeMessage());

        assertTrue(session.getPlayer().getInventory().contains(board.getItemId()));
        assertTrue(session.getPlayer().getInventory().contains(journal.getItemId()));
    }

    @Test
    void testMissingItem() {
        factory.create(parser.parse("use camera")).execute(session);
        assertEquals(GameConstants.Messages.USE_ITEM_NOT_FOUND, session.takeMessage());
    }

    @Test
    void testMissingTarget() {
        factory.create(parser.parse("use")).execute(session);
        assertEquals(GameConstants.Messages.USE_TARGET_REQUIRED, session.takeMessage());
    }

    @Test
    void testObserve() {
        // unknown item
        factory.create(parser.parse("use camera")).execute(session);
        assertEquals(Set.of(), session.getObservedActions());

        factory.create(parser.parse("use board")).execute(session);
        assertEquals(Set.of("bridge/use/notice-board"), session.getObservedActions());
    }
}
