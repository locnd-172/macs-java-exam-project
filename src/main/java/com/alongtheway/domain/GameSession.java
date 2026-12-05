package com.alongtheway.domain;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.Journal;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;

/**
 * One play session of the game: the world, the player, the assessment engine, and the response message.
 */
public class GameSession {

    /**
     * Unique identifier of the game session.
     */
    private UUID sessionId;

    /**
     * World containing all locations and their connections.
     */
    private World world;

    /**
     * Player participating in this game session.
     */
    private Player player;

    /**
     * Engine responsible for recording actions and generating assessment reports.
     */
    private AssessmentEngine assessmentEngine;

    /**
     * Journal entries indexed by their unique keys.
     */
    private Map<String, JournalEntry> journalEntries;

    /**
     * Date and time when the game session started.
     */
    private LocalDateTime startedAt;

    /**
     * Date and time when the game session was last saved.
     */
    private LocalDateTime savedAt;

    /**
     * Message waiting to be displayed to the player.
     */
    private String message = GameConstants.Text.EMPTY;

    /**
     * Creates a game session.
     *
     * @param world            the world
     * @param player           the player
     * @param assessmentEngine records the observations and builds the report
     * @param journalEntries   the journal line of each clue, by key
     */
    public GameSession(
        World world,
        Player player,
        AssessmentEngine assessmentEngine,
        Map<String, JournalEntry> journalEntries
    ) {
        this.sessionId = UUID.randomUUID();
        this.world = world;
        this.player = player;
        this.assessmentEngine = assessmentEngine;
        this.journalEntries = journalEntries;
        this.startedAt = LocalDateTime.now();
    }

    /**
     * Returns the id of the session.
     *
     * @return the session id
     */
    public UUID getSessionId() {
        return sessionId;
    }

    /**
     * Returns the world.
     *
     * @return the world
     */
    public World getWorld() {
        return world;
    }

    /**
     * Returns the player.
     *
     * @return the player
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Returns the assessment engine.
     *
     * @return the assessment engine
     */
    public AssessmentEngine getAssessmentEngine() {
        return assessmentEngine;
    }

    /**
     * Records an action the player did on a target in the current location.
     * A location has one answer.
     * After it, a later action that could have been an answer only shows a neutral line, if the location has one.
     * Whatever the answer, the journal line of the target is added once.
     *
     * @param action   the action
     * @param targetId the ID of the target (a character or an item)
     * @param content  the story texts
     */
    public void observe(String action, String targetId, NarrativeContent content) {
        Location location = this.player.getLocation();
        String locationId = location.getLocationId();

        addJournalEntry(locationId, action, targetId);

        if (this.assessmentEngine.observe(locationId, action, targetId)) {
            return;
        }

        // no content: the action keeps its own message (like take)
        if (content == null) {
            return;
        }

        // a location without an after text keeps result of the scoring action
        if (this.assessmentEngine.hasRecord(locationId)
            && this.assessmentEngine.hasObservations(locationId, action, targetId)
            && content.hasAfter(location)
        ) {
            respond(content.message(location, null, null, NarrativeContent.AFTER));
        }
    }

    /**
     * Adds the journal line of a clue.
     *
     * @param locationId the ID of the current location
     * @param action     the action
     * @param targetId   the ID of the target (a character or an item)
     */
    private void addJournalEntry(String locationId, String action, String targetId) {
        // find entry based on its key
        String entryKey = JournalEntry.key(locationId, action, targetId);
        JournalEntry entry = this.journalEntries.get(entryKey);

        // add entry to player's journal
        Journal journal = this.player.getJournal();
        if (entry != null && !journal.listEntries().contains(entry)) {
            journal.addEntry(entry);
        }
    }

    /**
     * Checks whether the game can end: the player has acted in an exit location.
     *
     * @return true if the current location is an exit with a record
     */
    public boolean canFinish() {
        Location location = this.player.getLocation();

        return location.isExit() && this.assessmentEngine.hasRecord(location.getLocationId());
    }

    /**
     * Sets the message the player will see.
     *
     * @param message the response message
     */
    public void respond(String message) {
        if (message != null && !message.isBlank()) {
            this.message = message;
        }
    }

    /**
     * Gives the message set by the action and clears it.
     *
     * @return the message, or an empty string
     */
    public String takeMessage() {
        String result = message;
        message = GameConstants.Text.EMPTY;
        return result;
    }
}