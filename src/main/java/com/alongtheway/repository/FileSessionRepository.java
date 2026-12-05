package com.alongtheway.repository;

import com.alongtheway.domain.GameSession;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * Stores and retrieves game sessions using files.
 */
public class FileSessionRepository implements SessionRepository {

    /**
     * Directory where game session save files are stored.
     */
    private Path directory;

    /**
     * Creates a repository using the given directory for save files.
     *
     * @param directory the directory where game sessions are stored
     */
    public FileSessionRepository(Path directory) {
        this.directory = directory;
    }

    /**
     * Returns the directory used for save files.
     *
     * @return the save directory
     */
    public Path getDirectory() {
        return directory;
    }

    @Override
    public void save(GameSession session) throws IOException {
        // TODO: write the session to a file
    }

    @Override
    public GameSession load(String sessionId) throws IOException {
        // TODO: read the session back from file.
        throw new UnsupportedOperationException("");
    }

    @Override
    public List<GameSession> listByPlayer(String playerName) throws IOException {
        // TODO: find the saves of the player.
        throw new UnsupportedOperationException("");
    }
}