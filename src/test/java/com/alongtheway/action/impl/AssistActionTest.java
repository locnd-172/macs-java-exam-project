package com.alongtheway.action.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.repository.NarrationRepository;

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

		garden = new Location("garden", "garden", "garden", List.of());
		cafe = new Location("cafe", "cafe", "cafe", List.of());

		thomas = new Character("liam", "Liam", "gardener", List.of("gardener"));

		garden.addCharacter(thomas);
		cafe.addCharacter(new Character("Mara", "cafe owner", List.of("barista")));

		world.addLocations(List.of(garden, cafe));
		player = new Player("player01", "Test Player", garden, new Journal());

		factory = new ActionFactory(new NarrationRepository().load());
		parser = new CommandParser();

		session = new GameSession(world, player);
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
}
