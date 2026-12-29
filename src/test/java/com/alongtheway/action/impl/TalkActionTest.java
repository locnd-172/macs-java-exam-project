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

class TalkActionTest {
    private GameSession session;
    private ActionFactory factory;
    private CommandParser parser;

    @BeforeEach
    void setUp() throws IOException {
        World world = new World();

        Location bookshop = new Location("old-bookshop", "The Bookshop", List.of());
        Location cafe = new Location("cafe", "cafe", List.of());
        bookshop.addCharacter(new Character("alex", "Alex", List.of("bookseller", "bookshop owner")));
        bookshop.addCharacter(new Character("jules", "Jules", List.of("local")));
        bookshop.addCharacter(new Character("tom", "Tom", List.of()));
        cafe.addCharacter(new Character("emma", "Emma", List.of("cafe owner")));

        world.addLocation(bookshop);
        world.addLocation(cafe);

        Player player = new Player("Test Player", bookshop, new Journal());

        session = new GameSession(world, player, new AssessmentEngine(List.of(), Map.of()), Map.of());
        factory = new ActionFactory(TestNarration.content());
        parser = new CommandParser();
    }

    @Test
    void testTalkToCharacter() {
        factory.create(parser.parse("talk to Alex")).execute(session);
        assertEquals("Alex - encounter.", session.takeMessage());

        factory.create(parser.parse("speak with bookshop owner")).execute(session);
        assertEquals("Alex - encounter.", session.takeMessage());
    }

    @Test
    void testAskAboutTopic() {
        factory.create(parser.parse("ask Alex about the journal")).execute(session);
        assertEquals("Alex - journal.", session.takeMessage());

        factory.create(parser.parse("ask about the journal")).execute(session);
        assertEquals(
            String.format(GameConstants.Messages.TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER, "the journal"),
            session.takeMessage()
        );

        factory.create(parser.parse("ask about a letter to Alex")).execute(session);
        assertEquals(
            String.format(GameConstants.Messages.TALK_RESPONSE_WITH_TOPIC_NO_CHARACTER, "a letter to Alex"),
            session.takeMessage()
        );
    }

    @Test
    void testAskNoTopic() {
        factory.create(parser.parse("ask about")).execute(session);
        assertEquals(GameConstants.Messages.TALK_GENERAL_RESPONSE, session.takeMessage());
    }

    @Test
    void testTopicIsCharacter() {
        factory.create(parser.parse("ask Alex about Jules")).execute(session);
        assertEquals("Alex - default.", session.takeMessage());
    }

    @Test
    void testUnknownCharacter() {
        factory.create(parser.parse("talk to Bob")).execute(session);
        assertEquals(GameConstants.Messages.TALK_CHARACTER_NOT_FOUND, session.takeMessage());
    }

    @Test
    void testObserve() {
        Dimension definition = new Dimension(AssessmentDimension.SOCIABILITY, 1);
        AssessmentEngine engine = new AssessmentEngine(
            List.of(),
            Map.of(TextUtils.key("old-bookshop", "talk", "alex"), List.of(definition))
        );
        GameSession observed = new GameSession(session.getWorld(), session.getPlayer(), engine, Map.of());

        // unknown or no character
        factory.create(parser.parse("talk to Bob")).execute(observed);
        factory.create(parser.parse("ask about the journal")).execute(observed);
        assertEquals(Set.of(), observed.getObservedActions());

        factory.create(parser.parse("talk to Alex")).execute(observed);
        assertEquals(Set.of("old-bookshop/talk/alex"), observed.getObservedActions());
    }

}
