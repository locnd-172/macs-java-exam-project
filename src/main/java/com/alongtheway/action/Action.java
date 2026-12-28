package com.alongtheway.action;

import com.alongtheway.domain.GameSession;

/**
 * Something the player can do, such as moving or taking an item.
 * Each command typed by the player becomes one action.
 */
public interface Action {

    /**
     * Executes the action.
     * 
     * @param session the current game session
     */
    void execute(GameSession session);
}
