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

    public boolean isComplete(GameSession session) {
        return isReady(session) && resolves.stream()
                                           .map(action -> keyAtCurrentLocation(session, action))
                                           .anyMatch(session::hasObserved);
    }

    public boolean isReady(GameSession session) {
        return requires.stream()
                       .map(action -> keyAtCurrentLocation(session, action))
                       .allMatch(session::hasObserved);
    }

    private String keyAtCurrentLocation(GameSession session, String localKey) {
        return JournalEntry.key(session.getPlayer().getLocation().getLocationId(), localKey);
    }
}
