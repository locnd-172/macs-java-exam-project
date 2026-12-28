package com.alongtheway.action.impl;

import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.config.enums.AssessmentDimension;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.assessment.Dimension;
import com.alongtheway.util.TextUtils;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.fixture.TestNarration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExamineActionTest {
    private World world;
    private Location bookshop;
    private Player player;

    private Item journal;
    private Item photo;
    private Item board;
    private Character alex;

    private ActionFactory factory;
    private CommandParser parser;
    private GameSession session;

    @BeforeEach
    void setUp() throws IOException {
        world = new World();

        bookshop = new Location("old-bookshop", "The Bookshop", List.of());
        world.addLocation(bookshop);

        journal = new Item("old-journal", "The Mysterious Journal", List.of("journal", "old journal"));
        photo = new Item("photo", "photo", List.of("picture"));
        board = new Item("notice-board", "Notice Board", List.of("board"));

        alex = new Character("alex", "Alex", List.of("bookseller"));

        bookshop.addItem(journal);
        bookshop.addItem(photo);
        bookshop.addCharacter(alex);

        player = new Player("Test Player", bookshop, new Journal());
        player.takeItem(board);

        session = new GameSession(world, player, new AssessmentEngine(List.of(), Map.of()), Map.of());
        factory = new ActionFactory(TestNarration.content());
        parser = new CommandParser();
    }

    @Test
    void testExamineLocationItem() {
        factory.create(parser.parse("read the journal")).execute(session);
        assertEquals("The Mysterious Journal - examine.", session.takeMessage());

        factory.create(parser.parse("look at the photo")).execute(session);
        assertEquals(GameConstants.Messages.GENERIC_NARRATION, session.takeMessage());
    }

    @Test
    void testExamineInventoryItem() {
        factory.create(parser.parse("inspect board")).execute(session);
        assertEquals("Notice Board - examine.", session.takeMessage());
    }

    @Test
    void testExamineCharacter() {
        factory.create(parser.parse("look at the bookseller")).execute(session);
        assertEquals("Alex - encounter.", session.takeMessage());
    }

    @Test
    void testExamineLocation() {
        factory.create(parser.parse("look around")).execute(session);
        assertEquals("The Bookshop - arrival.", session.takeMessage());

        factory.create(parser.parse("look")).execute(session);
        assertEquals("The Bookshop - arrival.", session.takeMessage());

        // a location without text
        player.setLocation(new Location("field", "field", List.of()));
        factory.create(parser.parse("look")).execute(session);
        assertEquals(GameConstants.Messages.GENERIC_NARRATION, session.takeMessage());
    }

    @Test
    void testTargetNotFound() {
        factory.create(parser.parse("view the bag")).execute(session);
        assertEquals(GameConstants.Messages.EXAMINE_TARGET_NOT_FOUND, session.takeMessage());
    }

    @Test
    void testObserve() {
        Dimension definition = new Dimension(AssessmentDimension.CURIOSITY, 1);

        AssessmentEngine engine = new AssessmentEngine(
            List.of(),
            Map.of(TextUtils.key("old-bookshop", "examine", "old-journal"), List.of(definition))
        );
        GameSession observed = new GameSession(world, player, engine, Map.of());

        // no target
        factory.create(parser.parse("look around")).execute(observed);
        // unknown item
        factory.create(parser.parse("view the bag")).execute(observed);
        assertEquals(Set.of(), observed.getObservedActions());

        factory.create(parser.parse("read the journal")).execute(observed);
        assertEquals(Set.of("old-bookshop/examine/old-journal"), observed.getObservedActions());
    }
}
