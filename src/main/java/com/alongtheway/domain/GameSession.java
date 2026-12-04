package com.alongtheway.domain;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.World;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

/**
 * One play session of the game: the world, the player, the assessment engine, and the response message.
 */
public class GameSession {

    private UUID sessionId;
    private World world;
    private Player player;
    private AssessmentEngine assessmentEngine;
    private Map<String, Map<String, JournalEntry>> journalEntries;
    private LocalDateTime startedAt;
    private LocalDateTime savedAt;

    private String message = GameConstants.Text.EMPTY;

    /**
     * Creates a game session.
     *
     * @param world            the world
     * @param player           the player
     * @param assessmentEngine records the observations and builds the report
     * @param journalEntries   the entry of each answer, by action and target ID
     */
    public GameSession(
        World world,
        Player player,
        AssessmentEngine assessmentEngine,
        Map<String, Map<String, JournalEntry>> journalEntries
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
     * After it, a later action that could have been an answer only shows a neutral line.
     *
     * @param action   the action
     * @param targetId the ID of the target (a character or an item)
     * @param content  the story texts
     */
    public void observe(String action, String targetId, NarrativeContent content) {
        Location location = this.player.getLocation();
        String locationId = location.getLocationId();

        if (this.assessmentEngine.observe(locationId, action, targetId)) {
            addJournalEntry(action, targetId);
            return;
        }

        // no content: the action keeps its own message (like take)
        if (content == null) {
            return;
        }

        if (this.assessmentEngine.hasRecord(locationId)
            && this.assessmentEngine.hasObservations(locationId, action, targetId)) {
            respond(content.message(location, null, null, NarrativeContent.AFTER));
        }
    }

    /**
     * Adds the journal entry of an answer, if it has one.
     *
     * @param action   the action
     * @param targetId the ID of the target (a character or an item)
     */
    private void addJournalEntry(String action, String targetId) {
        JournalEntry entry = this.journalEntries
            .getOrDefault(action, Map.of())
            .get(targetId);

        if (entry != null) {
            this.player.getJournal().addEntry(entry);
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
