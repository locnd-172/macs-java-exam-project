package com.alongtheway.domain.world;

import java.util.List;

import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.narrative.JournalEntry;

/**
 * The task in a location that player needs to complete.
 */
public class LocationTask {

    private final String characterId;
    private final List<String> resolves;
    private final List<String> requires;

    /**
     * Creates a task with its character, resolving actions and prerequisites.
     *
     * @param characterId ID of the associated character, or an empty string
     * @param resolves    actions that can complete the task
     * @param requires    actions that must be observed first
     */
    public LocationTask(String characterId, List<String> resolves, List<String> requires) {
        this.characterId = characterId;
        this.resolves = List.copyOf(resolves);
        this.requires = List.copyOf(requires);
    }

    /**
     * @return the associated character's ID
     */
    public String getCharacterId() {
        return characterId;
    }

    /**
     * @return the actions that can complete this task
     */
    public List<String> getResolves() {
        return resolves;
    }

    /**
     * Checks whether all prerequisites and at least one resolving action were made.
     *
     * @param session the current game session
     * @return true if the task is complete
     */
    public boolean isComplete(GameSession session) {
        return isReady(session) && resolves.stream()
                                           .map(action -> getTaskKey(session, action))
                                           .anyMatch(session::hasObserved);
    }

    /**
     * Checks whether all prerequisite actions were done.
     *
     * @param session the current game session
     * @return true if every prerequisite was done, or there are none
     */
    public boolean isReady(GameSession session) {
        return requires.stream()
                       .map(action -> getTaskKey(session, action))
                       .allMatch(session::hasObserved);
    }

    /**
     * Adds the player's current location ID to an action/target key.
     *
     * @param session the current game session
     * @param taskKey the action/target key
     * @return the location/action/target key used for observations
     */
    private String getTaskKey(GameSession session, String taskKey) {
        return JournalEntry.key(
            session.getPlayer().getLocation().getLocationId(),
            taskKey
        );
    }
}
