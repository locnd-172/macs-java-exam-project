package com.alongtheway.domain.world;

import com.alongtheway.domain.GameSession;
import com.alongtheway.domain.condition.Condition;

import java.util.ArrayList;
import java.util.List;

/**
 * A one-directional way from a location to another location.
 * The player can go through it only when all its conditions are met.
 */
public class Link {

    /**
     * Location the link leads to.
     */
    private final Location destination;

    /**
     * Conditions that must all be met before the player can pass.
     */
    private final List<Condition> conditions = new ArrayList<>();

    /**
     * Creates a link.
     *
     * @param destination the location the link leads to
     * @param conditions  the conditions of the link, none for a link that is always open
     */
    public Link(Location destination, List<Condition> conditions) {
        this.destination = destination;
        if (conditions != null) {
            this.conditions.addAll(conditions);
        }
    }

    /**
     * Returns the location the link leads to.
     *
     * @return the destination
     */
    public Location getDestination() {
        return destination;
    }

    /**
     * Checks whether the player can go through the link.
     *
     * @param session the current game session
     * @return true if every condition is met
     */
    public boolean isOpen(GameSession session) {
        return this.conditions.stream()
                              .allMatch(condition -> condition.isMet(session));
    }
}
