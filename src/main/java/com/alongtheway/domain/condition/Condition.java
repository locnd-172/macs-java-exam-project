package com.alongtheway.domain.condition;

import com.alongtheway.domain.GameSession;

/**
 * A condition a link needs before the player can go through it.
 */
public interface Condition {

    /**
     * Checks whether the condition is met.
     *
     * @param session the current game session
     * @return true if the condition is met
     */
    boolean isMet(GameSession session);
}
