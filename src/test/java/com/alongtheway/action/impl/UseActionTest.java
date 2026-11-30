package com.alongtheway.action.impl;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.assessment.ObservationDefinition;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.repository.NarrationRepository;

class UseActionTest {
    private GameSession session;
    private ActionFactory factory;
    private CommandParser parser;
    private Item board;
    private Item journal;

    @BeforeEach
    void setUp() throws IOException {
        World world = new World();
        Location bridge = new Location("bridge", "bridge", "old bridge", List.of());
        world.addLocations(List.of(bridge));

        Player player = new Player("player01", "Test Player", bridge, new Journal());
        board = new Item("notice-board", "notice board", List.of("board"));
        journal = new Item("old-journal", "old journal", List.of("journal"));

        player.takeItem(board);
        player.takeItem(journal);

        session = new GameSession(world, player);
        factory = new ActionFactory(new NarrationRepository().load());
        parser = new CommandParser();
    }

    @Test
    void testUseItem() {
        factory.create(parser.parse("use board")).execute(session);
        assertEquals("Notice Board - use.", session.takeMessage());

        factory.create(parser.parse("try journal")).execute(session);
        assertEquals("The Mysterious Journal - use.", session.takeMessage());

        assertTrue(session.getPlayer().getInventory().contains(board));
        assertTrue(session.getPlayer().getInventory().contains(journal));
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
        ObservationDefinition definition = new ObservationDefinition(AssessmentDimension.CURIOSITY, 1, 1.0);

        AssessmentEngine engine = new AssessmentEngine(
            List.of(),
            Map.of("bridge", Map.of("use", List.of(definition)))
        );
        GameSession observed = new GameSession(session.getWorld(), session.getPlayer(), engine);

        // unknown item
        factory.create(parser.parse("use camera")).execute(observed);
        assertEquals(0, engine.getRecords().size());

        factory.create(parser.parse("use board")).execute(observed);
        assertEquals(1, engine.getRecords().size());
    }
}
