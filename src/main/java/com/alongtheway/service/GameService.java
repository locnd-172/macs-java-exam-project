package com.alongtheway.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import com.alongtheway.action.Action;
import com.alongtheway.action.ActionFactory;
import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.AssessmentEngine;
import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.assessment.Archetype;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.World;
import com.alongtheway.parser.Command;
import com.alongtheway.parser.CommandParser;
import com.alongtheway.parser.CommandVerb;
import com.alongtheway.repository.ArchetypeRepository;
import com.alongtheway.repository.JournalRepository;
import com.alongtheway.repository.NarrationRepository;
import com.alongtheway.repository.ObservationRepository;
import com.alongtheway.repository.WorldRepository;

/**
 * Manages the game flow, from starting a game to finishing it.
 */
public class GameService {

    /**
     * Represents the different states of the game.
     */
    private enum State {
        NO_GAME,
        AWAITING_NAME,
        IN_PROGRESS,
        FINISHED
    }

    /**
     * Parses the commands entered by the player.
     */
    private final CommandParser parser = new CommandParser();

    /**
     * Creates the actions corresponding to player commands.
     */
    private final ActionFactory actionFactory;

    /**
     * Loads the game world and its locations.
     */
    private final WorldRepository worldRepository;

    /**
     * Contains the available assessment archetypes.
     */
    private final List<Archetype> archetypes;

    /**
     * Loads the assessment observation definitions.
     */
    private final ObservationRepository observationRepository;

    /**
     * Contains the journal entries available in the game.
     */
    private final Map<String, JournalEntry> journalEntries;

    /**
     * Provides the introduction, ending, and narrative responses.
     */
    private final NarrativeContent content;

    /**
     * Tracks the current state of the game.
     */
    private State state = State.NO_GAME;

    /**
     * Stores the name entered by the player.
     */
    private String playerName = GameConstants.Defaults.PLAYER_NAME;

    /**
     * Holds the current game session.
     */
    private GameSession session;

    /**
     * Creates the service and loads the game files.
     *
     * @throws IOException if a game file is missing or is not valid JSON
     */
    public GameService() throws IOException {
        this.worldRepository = new WorldRepository();
        this.archetypes = new ArchetypeRepository().load();
        this.content = new NarrationRepository().load();
        this.observationRepository = new ObservationRepository();
        this.journalEntries = new JournalRepository().load();
        this.actionFactory = new ActionFactory(this.content);
    }

    /**
     * Checks whether the player is in a game, including while awaiting the name.
     *
     * @return true until the player quits
     */
    public boolean isInGame() {
        return this.state != State.NO_GAME;
    }

    /**
     * Begins a game, awaiting the player's name.
     *
     * @return the question to ask
     */
    public String newGame() {
        return enterNextState(State.AWAITING_NAME);
    }

    /**
     * General handler for input command when in game.
     *
     * @param input the player's line
     * @return the text to show
     */
    public String handleInGame(String input) {
        String text = switch (this.state) {
            case AWAITING_NAME -> handleStart(input);
            case IN_PROGRESS -> handleCommand(input);
            case FINISHED -> enterNextState(State.NO_GAME);
            case NO_GAME -> GameConstants.Messages.UNKNOWN_INPUT;
        };

        return fillPlaceholders(text);
    }

    /**
     * Fills the text with placeholders.
     *
     * @param text the text to fill
     * @return the text with placeholders filled in
     */
    private String fillPlaceholders(String text) {
        return text.replace(GameConstants.Text.PLAYER_PLACEHOLDER, this.playerName);
    }

    /**
     * Handles player's name input, starting game.
     *
     * @param input the typed name (could be blank)
     * @return the intro of the game
     */
    private String handleStart(String input) {
        String name = input == null ? GameConstants.Text.EMPTY : input.trim();

        this.playerName = name.isEmpty() ? GameConstants.Defaults.PLAYER_NAME : name;
        return enterNextState(State.IN_PROGRESS);
    }

    /**
     * Handles player's command when in game.
     *
     * @param input the typed command
     * @return the text to show
     */
    private String handleCommand(String input) {
        Command command = this.parser.parse(input);

        if (command != null && command.getVerb() == CommandVerb.QUIT) {
            return enterNextState(State.NO_GAME);
        }

        Action action = this.actionFactory.create(command);
        if (action == null) {
            return GameConstants.Messages.UNKNOWN_INPUT;
        }

        action.execute(this.session);
        String message = this.session.takeMessage();

        if (this.session.canFinish()) {
            return message
                + GameConstants.Text.NEW_LINE
                + GameConstants.Text.NEW_LINE
                + enterNextState(State.FINISHED);
        }

        return message;
    }

    /**
     * Moves to a state and does what entering it means.
     *
     * @param next the state to move to
     * @return the text to show on entering it
     */
    private String enterNextState(State next) {
        this.state = next;

        return switch (next) {
            case AWAITING_NAME -> GameConstants.Messages.ASK_NAME;
            case IN_PROGRESS -> startGame();
            case FINISHED -> endGame();
            case NO_GAME -> {
                this.session = null;
                yield GameConstants.Messages.LEFT_GAME;
            }
        };
    }

    /**
     * Starts the game by creating its session.
     *
     * @return the intro of the game
     */
    private String startGame() {
        World world = this.worldRepository.load();

        Player player = new Player(
            this.playerName,
            world.getStartingLocation(),
            new Journal()
        );

        AssessmentEngine assessment = new AssessmentEngine(
            this.archetypes,
            this.observationRepository.load()
        );

        this.session = new GameSession(world, player, assessment, this.journalEntries);

        return GameConstants.Messages.GREETING
            + GameConstants.Text.NEW_LINE
            + this.content.getIntro();
    }

    /**
     * Ends the game and displays the player's assessment report.
     *
     * @return the final report and finish prompt
     */
    private String endGame() {
        return this.content.getEnding()
            + GameConstants.Text.NEW_LINE
            + GameConstants.Text.NEW_LINE
            + GameConstants.Messages.JOURNAL_REFLECTION_INTRO
            + GameConstants.Text.NEW_LINE
            + this.session.getPlayer().getJournal().toDisplayString()
            + GameConstants.Text.NEW_LINE
            + GameConstants.Text.NEW_LINE
            + this.session.getAssessmentEngine().report(this.session.getObservedActions()).toDisplayString()
            + GameConstants.Text.NEW_LINE
            + GameConstants.Messages.FINISH_PROMPT;
    }
}
