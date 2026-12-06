package com.alongtheway.action.impl;

import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelpActionTest {

    @Test
    void testListsCommands() {
        Location square = new Location("square", "village square", null, List.of());
        World world = new World();
        world.addLocation(square);
        GameSession session = new GameSession(
            world,
            new Player("player01", "Test Player", square, new Journal()),
            new AssessmentEngine(List.of(), Map.of()),
            Map.of()
        );

        new ActionFactory(new NarrativeContent()).create(new CommandParser().parse("help")).execute(session);

        assertEquals(GameConstants.Messages.HELP_COMMANDS, session.takeMessage());
    }
}
