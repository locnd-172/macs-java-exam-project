package com.alongtheway.action.impl;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.alongtheway.action.Action;
import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.condition.ObservedCondition;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Direction;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.fixture.TestNarration;
import com.alongtheway.parser.Command;
import com.alongtheway.parser.CommandParser;

public class MoveActionTest {

    private World world;
    private Location square;
    private Location cafe;
    private Location bookshop;
    private Location garden;
    private Location entrance;
    private Player player;
    private Journal journal;

    private ActionFactory actionFactory;
    private CommandParser parser;
    private GameSession session;

    @BeforeEach
    void setUp() throws IOException {
        world = new World();

        entrance = new Location("village-entrance", "village entrance", List.of());
        square = new Location("village-square", "village square", List.of("square"));
        cafe = new Location("cafe", "café", List.of());
        bookshop = new Location("old-bookshop", "old bookshop", List.of());
        garden = new Location("garden", "garden", List.of());

        entrance.addLink(Direction.NORTH, square);
        square.addLink(Direction.EAST, cafe);
        cafe.addLink(Direction.EAST, bookshop);
        cafe.addLink(Direction.NORTH, garden);

        world.addLocation(entrance);
        world.addLocation(square);
        world.addLocation(cafe);
        world.addLocation(bookshop);
        world.addLocation(garden);

        journal = new Journal();
        player = new Player("Test Player", entrance, journal);

        actionFactory = new ActionFactory(TestNarration.content());
        parser = new CommandParser();
        session = new GameSession(world, player, new AssessmentEngine(List.of(), Map.of()), Map.of());
    }

    private void go(String input) {
        actionFactory.create(parser.parse(input)).execute(session);
    }

    @Test
    void testMoveToLinkedLocation() {
        Command command = parser.parse("head to the square");
        Action action = actionFactory.create(command);
        action.execute(session);

        assertSame(square, player.getLocation());
        assertEquals("Village Square - arrival.", session.takeMessage());
    }

    @Test
    void testMoveToUnlinkedLocation() {
        Action action = actionFactory.create(parser.parse("visit the garden"));
        action.execute(session);

        assertSame(entrance, player.getLocation());
        assertEquals(GameConstants.Messages.MOVE_BLOCKED, session.takeMessage());
    }

    @Test
    void testMoveToCurrentLocation() {
        Action action = actionFactory.create(parser.parse("go village entrance"));
        action.execute(session);

        assertSame(entrance, player.getLocation());
        assertEquals(GameConstants.Messages.MOVE_ALREADY_THERE, session.takeMessage());
    }

    @Test
    void testMoveByDirection() {
        // direction with an exit
        go("go north");
        assertSame(square, player.getLocation());
        assertEquals("Village Square - arrival.", session.takeMessage());

        // filler words are ignored
        go("walk to the east");
        assertSame(cafe, player.getLocation());
        assertEquals("Every Half Café - arrival.", session.takeMessage());

        // direction without an exit
        go("go south");
        assertSame(cafe, player.getLocation());
        assertEquals(GameConstants.Messages.MOVE_UNKNOWN, session.takeMessage());

        // unsupported directions
        for (String input : List.of("go ahead", "move forwards", "move backwards", "move left", "move right")) {
            go(input);
            assertSame(cafe, player.getLocation());
            assertEquals(GameConstants.Messages.MOVE_UNKNOWN, session.takeMessage());
        }

        // missing target
        go("go");
        assertSame(cafe, player.getLocation());
        assertEquals(GameConstants.Messages.MOVE_UNKNOWN, session.takeMessage());
    }

    @Test
    void testMoveToUnknownLocation() {
        Action action = actionFactory.create(parser.parse("go lighthouse"));
        action.execute(session);

        assertSame(entrance, player.getLocation());
        assertEquals(GameConstants.Messages.MOVE_UNKNOWN, session.takeMessage());
    }

    @Test
    void testLinkWithCondition() {
        square.addLink(Direction.EAST, cafe, List.of(new ObservedCondition("village-square/use/notice-board")));

        go("go north");
        session.takeMessage();

        // closed, by direction and by name
        go("go east");
        assertSame(square, player.getLocation());
        assertEquals("Village Square - blocked.", session.takeMessage());

        go("go to the café");
        assertSame(square, player.getLocation());

        // open once the condition is met
        session.observe("use", "notice-board");
        go("go east");
        assertSame(cafe, player.getLocation());
    }
}
