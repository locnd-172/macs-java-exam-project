package com.alongtheway.domain;

import com.alongtheway.config.GameConstants;
import com.alongtheway.domain.narrative.NarrativeContent;
import com.alongtheway.domain.player.Player;
import com.alongtheway.domain.world.LocationTask;
import com.alongtheway.domain.world.World;
import com.alongtheway.util.TextUtils;

import java.util.HashSet;
import java.util.Set;

/**
 * One play session of the game: the world, the player, and the response message.
 */
public class GameSession {

    /**
     * World containing all locations and their connections.
     */
    private final World world;

    /**
     * Player participating in this game session.
     */
    private final Player player;

    /**
     * Set of the actions the player has done in this session, identified by `location/action/target`.
     */
    private final Set<String> observedActions = new HashSet<>();

    /**
     * Message waiting to be displayed to the player.
     */
    private String message = GameConstants.Text.EMPTY;

    /**
     * Creates a game session.
     *
     * @param world  the world
     * @param player the player
     */
    public GameSession(World world, Player player) {
        this.world = world;
        this.player = player;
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
     * Records an action the player did on a target in the current location.
     * Adds its journal entry, if it has one, the first time the action is done.
     *
     * @param action   the action
     * @param targetId the ID of the target (a character or an item)
     */
    public void observe(String action, String targetId) {
        String locationId = this.player.getLocation().getLocationId();
        String key = TextUtils.key(locationId, action, targetId);

        if (this.observedActions.add(key)) {
            this.player.getJournal().addEntry(locationId, key);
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
     * Checks whether the current location has a task and it is complete.
     *
     * @return true if the task is complete
     */
    public boolean isTaskComplete() {
        LocationTask task = this.player.getLocation().getTask();
        return task != null && task.isComplete(this);
    }

    /**
     * Gets the state for current location in game.
     *
     * @return `cleared` if its task is complete, otherwise `arrival`
     */
    public String locationTopic() {
        return isTaskComplete() ? NarrativeContent.CLEARED : NarrativeContent.ARRIVAL;
    }

    /**
     * Gets the state for current location when the player looks around.
     *
     * @return `cleared` if its task is complete, otherwise `look`
     */
    public String lookTopic() {
        return isTaskComplete() ? NarrativeContent.CLEARED : NarrativeContent.LOOK;
    }

    /**
     * Checks whether the player is at an exit location whose task is complete.
     *
     * @return true if the player can finish here
     */
    public boolean canFinish() {
        return this.player.getLocation().isExit() && isTaskComplete();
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
