package com.alongtheway.domain.condition;

import java.util.List;

import com.alongtheway.domain.GameSession;

/**
 * Met when the player has performed at least one of the specified actions.
 */
public class ObservedCondition implements Condition {

    /**
     * Action keys in the form `location/action/target`.
     */
    private final List<String> keys;

    /**
     * Creates the condition.
     *
     * @param key the key of the action (`location/action/target`)
     */
    public ObservedCondition(String key) {
        this(List.of(key));
    }

    /**
     * Creates a condition satisfied by any of the action keys.
     *
     * @param keys action keys in the form location/action/target
     */
    public ObservedCondition(List<String> keys) {
        this.keys = List.copyOf(keys);
    }

    /**
     * Checks whether the player has done at least one action.
     *
     * @param session the current game session
     * @return true if at least one action was observed
     */
    @Override
    public boolean isMet(GameSession session) {
        return this.keys.stream().anyMatch(session::hasObserved);
    }
}
