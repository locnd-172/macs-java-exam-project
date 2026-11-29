package com.alongtheway.action.impl;

import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Character;
import com.alongtheway.domain.world.Item;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.repository.NarrationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ExamineActionTest {
	private World world;
	private Location bookshop;
	private Player player;

	private Item book;
	private Item photo;
	private Item journal;
	private Character alex;

	private ActionFactory factory;
	private CommandParser parser;
	private GameSession session;

	@BeforeEach
	void setUp() throws IOException {
		world = new World();

		bookshop = new Location("old-bookshop", "bookshop", null, List.of());
		world.addLocations(List.of(bookshop));

		book = new Item("old-journal", "old book", List.of("book"));
		photo = new Item("photo", List.of("picture"));
		journal = new Item("notice-board", "journal", List.of("notebook"));

		alex = new Character("alex", "Alex", null, List.of("bookseller"));

		bookshop.addItem(book);
		bookshop.addItem(photo);
		bookshop.addCharacter(alex);

		player = new Player("player01", "Test Player", bookshop, new Journal());
		player.takeItem(journal);

		session = new GameSession(world, player);
		factory = new ActionFactory(new NarrationRepository().load());
		parser = new CommandParser();
	}

	@Test
	void testExamineLocationItem() {
		factory.create(parser.parse("read the book")).execute(session);
		assertEquals("The Mysterious Journal - examine.", session.takeMessage());

		factory.create(parser.parse("look at the photo")).execute(session);
		assertEquals(GameConstants.Messages.GENERIC_NARRATION, session.takeMessage());
	}

	@Test
	void testExamineInventoryItem() {
		factory.create(parser.parse("inspect notebook")).execute(session);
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
		player.setLocation(new Location("field", "field", null, List.of()));
		factory.create(parser.parse("look")).execute(session);
		assertEquals(GameConstants.Messages.GENERIC_NARRATION, session.takeMessage());
	}

	@Test
	void testTargetNotFound() {
		factory.create(parser.parse("view the bag")).execute(session);
		assertEquals(GameConstants.Messages.EXAMINE_TARGET_NOT_FOUND, session.takeMessage());
	}
}
