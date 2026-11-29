package com.alongtheway.service;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.UUID;

import com.alongtheway.action.Action;
import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.assessment.Archetype;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.Command;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.parser.CommandVerb;
import com.alongtheway.repository.ArchetypeRepository;
import com.alongtheway.repository.FileSessionRepository;
import com.alongtheway.repository.NarrationRepository;
import com.alongtheway.repository.SessionRepository;
import com.alongtheway.repository.WorldRepository;

public class GameService {

	private final CommandParser parser = new CommandParser();
	private final ActionFactory actionFactory;
	private final WorldRepository worldRepository;
	private final List<Archetype> archetypes;
	private final NarrativeContent content;
	private final SessionRepository sessionRepository;

	private GameSession session;

	/**
	 * Creates the service with default save folder.
	 *
	 * @throws IOException if a game file is missing or is not valid JSON
	 */
	public GameService() throws IOException {
		this(new FileSessionRepository(Path.of(GameConstants.Defaults.SAVE_DIRECTORY)));
	}

	/**
	 * Creates the service with custom save folder.
	 *
	 * @param sessionRepository stores and finds saved sessions
	 * @throws IOException if a game file is missing or is not valid JSON
	 */
	public GameService(SessionRepository sessionRepository) throws IOException {
		this.worldRepository = new WorldRepository();
		this.archetypes = new ArchetypeRepository().load();
		this.content = new NarrationRepository().load();
		this.actionFactory = new ActionFactory(this.content);
		this.sessionRepository = sessionRepository;
	}

	/**
	 * Starts a new game.
	 *
	 * @param playerName the player's name
	 * @return the intro of the game
	 */
	public String init(String playerName) {
		World world = this.worldRepository.load();

		Player player = new Player(
			UUID.randomUUID().toString(),
			playerName,
			world.getStartingLocation(),
			new Journal()
		);

		AssessmentEngine assessment = new AssessmentEngine(this.archetypes);

		this.session = new GameSession(world, player, assessment);

		return this.content.getIntro();
	}

	/**
	 * Handles input typed by the player.
	 *
	 * @param input the player's input
	 * @return the text to show
	 */
	public String handle(String input) {
		Command command = this.parser.parse(input);

		if (command != null && command.getVerb() == CommandVerb.QUIT) {
			this.session = null;
			return GameConstants.Messages.GOODBYE;
		}

		Action action = this.actionFactory.create(command);
		if (action == null) {
			return GameConstants.Messages.UNKNOWN_INPUT;
		}

		action.execute(this.session);
		return this.session.takeMessage();
	}

	/**
	 * Checks whether the game is in progress.
	 *
	 * @return true until the game ends or the player quits
	 */
	public boolean isRunning() {
		return this.session != null && this.session.isActive();
	}
}
