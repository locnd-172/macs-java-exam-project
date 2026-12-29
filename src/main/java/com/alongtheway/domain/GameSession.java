package com.alongtheway.domain;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.JournalEntry;
import com.alongtheway.util.TextUtils;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.Location;
import com.alongtheway.domain.world.LocationTask;
import com.alongtheway.domain.world.World;

/**
 * One play session of the game: the world, the player, the assessment engine, and the response message.
 */
public class GameSession {

    /**
     * World containing all locations and their connections.
     */
    private World world;

    /**
     * Player participating in this game session.
     */
    private Player player;

    /**
     * Engine responsible for scoring actions and generating assessment reports.
     */
    private AssessmentEngine assessmentEngine;

    /**
     * Journal entries indexed by their observed action keys.
     */
    private Map<String, JournalEntry> journalEntries;

    /**
     * Set of the actions the player has done in this session, identified by `location/action/target`.
     */
    private Set<String> observedActions = new HashSet<>();

    /**
     * Message waiting to be displayed to the player.
     */
    private String message = GameConstants.Text.EMPTY;

    /**
     * Creates a game session.
     *
     * @param world            the world
     * @param player           the player
     * @param assessmentEngine scores the actions and builds the report
     * @param journalEntries   the journal entry for each action, by key
     */
    public GameSession(
        World world,
        Player player,
        AssessmentEngine assessmentEngine,
        Map<String, JournalEntry> journalEntries
    ) {
        this.world = world;
        this.player = player;
        this.assessmentEngine = assessmentEngine;
        this.journalEntries = journalEntries;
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
     * Records task progress and updates the journal when a new scoring action has an insight.
     *
     * @param action   the action
     * @param targetId the ID of the target (a character or an item)
     */
    public void observe(String action, String targetId) {
        String locationId = this.player.getLocation().getLocationId();
        String key = TextUtils.key(locationId, action, targetId);

        if (this.observedActions.add(key) && this.assessmentEngine.isScored(key)) {
            updateJournalEntry(locationId, action, targetId);
        }
    }

    /**
     * Checks whether the player has done an action.
     *
     * @param key the key of the action - `location/action/target`
     * @return true if the action was observed
     */
    public boolean hasObserved(String key) {
        return this.observedActions.contains(key);
    }

    /**
     * Returns the keys of the actions the player has done.
     *
     * @return the keys, as `location/action/target`
     */
    public Set<String> getObservedActions() {
        return Set.copyOf(this.observedActions);
    }

    /**
     * Selects the description topic for the player's current location.
     *
     * @return `cleared` if its task is complete, otherwise `arrival`
     */
    public String locationTopic() {
        LocationTask task = player.getLocation().getTask();
        return task != null && task.isComplete(this) ? NarrativeContent.CLEARED : NarrativeContent.ARRIVAL;
    }

    /**
     * Replaces the location's journal entry when the action has an associated entry.
     *
     * @param locationId location of the action
     * @param action     recorded action
     * @param targetId   character or item acted on
     */
    private void updateJournalEntry(String locationId, String action, String targetId) {
        JournalEntry entry = journalEntries.get(TextUtils.key(locationId, action, targetId));
        if (entry != null) {
            player.getJournal().addJournalEntry(locationId, entry);
        }
    }

    /**
     * Checks whether an exit task is complete, or an exit without a task has a scored action.
     *
     * @return true if the player can finish here
     */
    public boolean canFinish() {
        Location location = this.player.getLocation();

        LocationTask task = location.getTask();
        return location.isExit()
            && (task != null ? task.isComplete(this) : hasScoredAction(location.getLocationId()));
    }

    /**
     * Checks whether the player has done a scored action in a location.
     *
     * @param locationId the location to check
     * @return true if one of the actions done there is scored
     */
    private boolean hasScoredAction(String locationId) {
        String prefix = locationId + GameConstants.Text.KEY_SEPARATOR;
        return this.observedActions.stream()
                                   .anyMatch(key -> key.startsWith(prefix)
                                       && this.assessmentEngine.isScored(key));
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
