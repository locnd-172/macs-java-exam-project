package com.alongtheway.domain.condition;

import com.alongtheway.domain.GameSession;

/**
 * Met when the task of the player's current location is complete.
 */
public class TaskCompletedCondition implements Condition {

    /**
     * Checks whether the current location has a task and it is complete.
     *
     * @param session the current game session
     * @return true if the task is complete
     */
    @Override
    public boolean isMet(GameSession session) {
        return session.isTaskComplete();
    }
}
