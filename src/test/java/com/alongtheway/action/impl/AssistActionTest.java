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

class AssistActionTest {
    private World world;

    private Location garden;
    private Location cafe;

    private Player player;

    private Character thomas;

    private ActionFactory factory;
    private CommandParser parser;
    private GameSession session;


    @BeforeEach
    void setUp() throws IOException {
        world = new World();

        garden = new Location("garden", "garden", List.of());
        cafe = new Location("cafe", "cafe", List.of());

        thomas = new Character("liam", "Liam", List.of("gardener"));

        garden.addCharacter(thomas);
        cafe.addCharacter(new Character("mara", "Mara", List.of("barista")));

        world.addLocation(garden);
        world.addLocation(cafe);
        player = new Player("Test Player", garden, new Journal());

        factory = new ActionFactory(TestNarration.content());
        parser = new CommandParser();

        session = new GameSession(world, player, new AssessmentEngine(List.of(), Map.of()), Map.of());
    }

    @Test
    void testAssistCharacter() {
        factory.create(parser.parse("help to the gardener")).execute(session);
        assertEquals("Liam - help.", session.takeMessage());
    }

    @Test
    void testUnknownCharacter() {
        factory.create(parser.parse("help Mara")).execute(session);
        assertEquals(GameConstants.Messages.ASSIST_CHARACTER_NOT_FOUND, session.takeMessage());
    }

    @Test
    void testMissingTarget() {
        factory.create(parser.parse("offer")).execute(session);
        assertEquals(GameConstants.Messages.ASSIST_TARGET_REQUIRED, session.takeMessage());
    }

    @Test
    void testObserve() {
        Dimension definition = new Dimension(AssessmentDimension.EMPATHY, 1);

        AssessmentEngine engine = new AssessmentEngine(
            List.of(),
            Map.of(TextUtils.key("garden", "assist", "liam"), List.of(definition))
        );
        GameSession observed = new GameSession(world, player, engine, Map.of());

        // unknown character
        factory.create(parser.parse("help Mara")).execute(observed);
        assertEquals(Set.of(), observed.getObservedActions());

        factory.create(parser.parse("help to the gardener")).execute(observed);
        assertEquals(Set.of("garden/assist/liam"), observed.getObservedActions());
    }
}
