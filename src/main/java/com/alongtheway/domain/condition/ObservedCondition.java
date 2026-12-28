package com.alongtheway.domain.condition;

import com.alongtheway.domain.GameSession;

/**
 * Met when the player has performed the specified action.
 */
public class ObservedCondition implements Condition {

    /**
     * Key of the action, in the form `location/action/target`.
     */
    private final String key;

    /**
     * Creates the condition.
     *
     * @param key the key of the action (`location/action/target`)
     */
    public ObservedCondition(String key) {
        this.key = key;
    }

    /**
     * Checks whether the player has done the action.
     *
     * @param session the current game session
     * @return true if the action was observed
     */
    @Override
    public boolean isMet(GameSession session) {
        return session.hasObserved(this.key);
    }
}
