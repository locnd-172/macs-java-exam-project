package com.alongtheway.repository;

import com.alongtheway.domain.GameSession;

import java.io.IOException;
import java.util.List;

/**
 * Defines how game sessions are saved and loaded.
 */
public interface SessionRepository {

    /**
     * Saves a game session.
     *
     * @param session the game session to save
     * @throws IOException if saving fails
     */
    void save(GameSession session) throws IOException;

    /**
     * Loads a saved game session.
     *
     * @param sessionId the ID of the session to load
     * @return the loaded game session
     * @throws IOException if loading fails
     */
    GameSession load(String sessionId) throws IOException;

    /**
     * Finds all saved sessions belonging to a player.
     *
     * @param playerName the name of the player
     * @return the player's saved sessions
     * @throws IOException if reading the saved sessions fails
     */
    List<GameSession> listByPlayer(String playerName) throws IOException;
}