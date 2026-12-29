package com.alongtheway.domain.world;

import java.util.List;

import com.alongtheway.domain.GameSession;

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
     * @param resolves    keys (`location/action/target`) of the actions that can complete the task
     * @param requires    keys of the actions that must be observed first
     */
    public LocationTask(String characterId, List<String> resolves, List<String> requires) {
        this.characterId = characterId;
        this.resolves = List.copyOf(resolves);
        this.requires = List.copyOf(requires);
    }

    /**
     * Gets character ID.
     * 
     * @return the associated character's ID
     */
    public String getCharacterId() {
        return characterId;
    }

    /**
     * Checks whether all prerequisites and at least one resolving action were made.
     *
     * @param session the current game session
     * @return true if the task is complete
     */
    public boolean isComplete(GameSession session) {
        return isReady(session) && resolves.stream().anyMatch(session::hasObserved);
    }

    /**
     * Checks whether all prerequisite actions were done.
     *
     * @param session the current game session
     * @return true if every prerequisite was done, or there are none
     */
    public boolean isReady(GameSession session) {
        return requires.stream().allMatch(session::hasObserved);
    }
}
